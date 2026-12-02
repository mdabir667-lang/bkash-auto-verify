package com.example.bkashautoverify

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import android.provider.Telephony

class SmsReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        if (intent.action != Telephony.Sms.Intents.SMS_RECEIVED_ACTION) return
        for (message in Telephony.Sms.Intents.getMessagesFromIntent(intent)) {
            val tx = SmsParser.parse(message.displayOriginatingAddress ?: "", message.messageBody ?: "") ?: continue
            context.getSharedPreferences("transactions", Context.MODE_PRIVATE).edit()
                .putString("latest_sender", tx.sender)
                .putString("latest_amount", tx.amount)
                .putString("latest_trx", tx.trxId)
                .putLong("latest_time", tx.receivedAt)
                .apply()
        }
    }
}
