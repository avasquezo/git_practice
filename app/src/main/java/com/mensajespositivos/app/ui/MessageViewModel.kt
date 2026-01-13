package com.mensajespositivos.app.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.CreationExtras
import com.mensajespositivos.app.data.Message
import com.mensajespositivos.app.data.MessageRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MessageViewModel(private val repository: MessageRepository) : ViewModel() {

    val allMessages: StateFlow<List<Message>> = repository.allMessages.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    val favoriteMessages: StateFlow<List<Message>> = repository.favoriteMessages.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = emptyList()
    )

    private val _currentMessage = MutableStateFlow<Message?>(null)
    val currentMessage: StateFlow<Message?> = _currentMessage.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    init {
        loadRandomMessage()
    }

    fun loadRandomMessage() {
        viewModelScope.launch {
            _isLoading.value = true
            _currentMessage.value = repository.getRandomMessage()
            _isLoading.value = false
        }
    }

    fun toggleFavorite(message: Message) {
        viewModelScope.launch {
            repository.toggleFavorite(message)
            // Reload current message to update favorite status
            if (_currentMessage.value?.id == message.id) {
                _currentMessage.value = repository.getMessageById(message.id)
            }
        }
    }

    fun getMessagesByCategory(category: String): StateFlow<List<Message>> {
        return repository.getMessagesByCategory(category).stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )
    }

    companion object {
        fun factory(repository: MessageRepository): ViewModelProvider.Factory =
            object : ViewModelProvider.Factory {
                @Suppress("UNCHECKED_CAST")
                override fun <T : ViewModel> create(
                    modelClass: Class<T>,
                    extras: CreationExtras
                ): T {
                    return MessageViewModel(repository) as T
                }
            }
    }
}
