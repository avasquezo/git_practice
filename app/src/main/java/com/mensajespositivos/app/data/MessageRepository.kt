package com.mensajespositivos.app.data

import kotlinx.coroutines.flow.Flow

class MessageRepository(private val messageDao: MessageDao) {

    val allMessages: Flow<List<Message>> = messageDao.getAllMessages()
    val favoriteMessages: Flow<List<Message>> = messageDao.getFavoriteMessages()

    suspend fun getRandomMessage(): Message? {
        return messageDao.getRandomMessage()
    }

    suspend fun getMessageById(id: Int): Message? {
        return messageDao.getMessageById(id)
    }

    fun getMessagesByCategory(category: String): Flow<List<Message>> {
        return messageDao.getMessagesByCategory(category)
    }

    suspend fun toggleFavorite(message: Message) {
        messageDao.updateFavoriteStatus(message.id, !message.isFavorite)
    }

    suspend fun updateMessage(message: Message) {
        messageDao.updateMessage(message)
    }
}
