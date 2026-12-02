package com.example.bkashautoverify

import android.Manifest
import android.app.Activity
import android.os.Bundle
import android.content.pm.PackageManager
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {
    private lateinit var monitorStatus: TextView
    private lateinit var monitorDescription: TextView
    private lateinit var detectionState: TextView
    private lateinit var amountValue: TextView
    private lateinit var trxValue: TextView
    private lateinit var permissionButton: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        monitorStatus = findViewById(R.id.monitorStatus)
        monitorDescription = findViewById(R.id.monitorDescription)
        detectionState = findViewById(R.id.detectionState)
        amountValue = findViewById(R.id.amountValue)
        trxValue = findViewById(R.id.trxValue)
        permissionButton = findViewById(R.id.permissionButton)

        permissionButton.setOnClickListener {
            requestPermissions(
                arrayOf(Manifest.permission.RECEIVE_SMS, Manifest.permission.READ_SMS),
                10
            )
        }
        findViewById<Button>(R.id.refreshButton).setOnClickListener { refresh() }
        refresh()
    }

    private fun refresh() {
        val receiveGranted = checkSelfPermission(Manifest.permission.RECEIVE_SMS) == PackageManager.PERMISSION_GRANTED
        val readGranted = checkSelfPermission(Manifest.permission.READ_SMS) == PackageManager.PERMISSION_GRANTED
        val enabled = receiveGranted && readGranted

        monitorStatus.text = if (enabled) "Permission on" else "Not enabled"
        monitorStatus.setBackgroundResource(
            if (enabled) R.drawable.bg_success_dot else R.drawable.bg_soft_icon
        )
        monitorStatus.setTextColor(
            if (enabled) android.graphics.Color.WHITE else getColor(R.color.pink_dark)
        )
        monitorDescription.text = if (enabled) {
            "SMS permission is enabled. Supported alerts may be detected locally on this phone."
        } else {
            "Allow SMS access to detect supported transaction alert formats on this phone."
        }
        permissionButton.text = if (enabled) "SMS access enabled" else "Enable SMS access"
        permissionButton.isEnabled = !enabled
        permissionButton.alpha = if (enabled) 0.65f else 1f

        val p = getSharedPreferences("transactions", MODE_PRIVATE)
        val trx = p.getString("latest_trx", null)
        if (trx == null) {
            detectionState.text = "Waiting for an alert"
            amountValue.text = "—"
            trxValue.text = "—"
        } else {
            detectionState.text = "Alert detected locally • Not payment-verified"
            amountValue.text = "৳ ${p.getString("latest_amount", "")}"
            trxValue.text = trx
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        if (requestCode == 10) {
            val granted = grantResults.isNotEmpty() && grantResults.all {
                it == PackageManager.PERMISSION_GRANTED
            }
            Toast.makeText(
                this,
                if (granted) "SMS access enabled" else "SMS permission not granted",
                Toast.LENGTH_LONG
            ).show()
            refresh()
        }
    }
}
