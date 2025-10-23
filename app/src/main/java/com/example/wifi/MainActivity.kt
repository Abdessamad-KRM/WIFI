package com.example.wifi

import android.content.Context
import android.net.ConnectivityManager
import android.net.Network
import android.net.NetworkCapabilities
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    private lateinit var tvStatus: TextView
    private lateinit var connectivityManager: ConnectivityManager

    private val networkCallback = object : ConnectivityManager.NetworkCallback() {
        override fun onAvailable(network: Network) {
            runOnUiThread {
                tvStatus.text = "✅ Connecté à Internet"
            }
        }

        override fun onLost(network: Network) {
            runOnUiThread {
                tvStatus.text = "❌ Connexion perdue"
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        tvStatus = findViewById(R.id.tvStatus)
        connectivityManager = getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager

        // Afficher l'état initial
        updateNetworkStatus()
    }

    override fun onStart() {
        super.onStart()
        // Écoute les changements réseau
        connectivityManager.registerDefaultNetworkCallback(networkCallback)
    }

    override fun onStop() {
        super.onStop()
        // Arrête d’écouter pour économiser la batterie
        connectivityManager.unregisterNetworkCallback(networkCallback)
    }

    private fun updateNetworkStatus() {
        val network = connectivityManager.activeNetwork
        val capabilities = connectivityManager.getNetworkCapabilities(network)

        val connected = capabilities?.hasCapability(NetworkCapabilities.NET_CAPABILITY_INTERNET) == true
        tvStatus.text = if (connected) {
            "✅ Connecté à Internet"
        } else {
            "❌ Non connecté à Internet"
        }
    }
}