package com.example.habiticaagain.data.dataremote.apiclient

import com.example.habiticaagain.data.dataremote.Notification
import kotlinx.coroutines.channels.BufferOverflow
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.receiveAsFlow
import javax.inject.Inject
import javax.inject.Singleton

interface NotificationsManager {

    suspend fun setNotifications(current: List<Notification>)

    suspend fun readNotifications() : Flow<Notification>
}
@Singleton
class NotificationsManagerImpl @Inject constructor(): NotificationsManager {

    private val notifications = Channel<Notification>(
        onBufferOverflow = BufferOverflow.DROP_OLDEST)

    override suspend fun setNotifications(current: List<Notification>) {
        current.forEach {
            notifications.send(it)
        }
    }

    override suspend fun readNotifications() = notifications.receiveAsFlow()
}
