package com.example.habiticaagain.data.dataremote.notifications

import com.example.habiticaagain.data.dataremote.notifications.NotificationData
import com.example.habiticaagain.data.dataremote.notifications.Reward

open class LoginIncentiveData : NotificationData {
    var message: String? = null
    var nextRewardAt: Int? = null
    var rewardText: String? = null
    var rewardKey: List<String>? = null
    var reward: List<Reward>? = null
}
