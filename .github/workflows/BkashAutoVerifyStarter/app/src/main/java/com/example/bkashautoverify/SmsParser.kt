package com.example.bkashautoverify

data class Transaction(val sender: String, val amount: String, val trxId: String, val receivedAt: Long)

object SmsParser {
    // Illustrative narrow parser only. SMS content is untrusted and is not proof of payment.
    fun parse(sender: String, body: String): Transaction? {
        if (!sender.contains("bKash", ignoreCase = true)) return null
        val amount = Regex("""(?:Tk|BDT)\.?\s*([0-9,]+(?:\.\d{1,2})?)""", RegexOption.IGNORE_CASE)
            .find(body)?.groupValues?.getOrNull(1) ?: return null
        val trx = Regex("""TrxID\s*[:：]?\s*([A-Za-z0-9]+)""", RegexOption.IGNORE_CASE)
            .find(body)?.groupValues?.getOrNull(1) ?: return null
        return Transaction(sender, amount.replace(",", ""), trx, System.currentTimeMillis())
    }
}
