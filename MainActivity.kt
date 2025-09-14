package com.example.fantasyconflictreborn

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme {
                BattleScreen()
            }
        }
    }
}

@Composable
fun BattleScreen() {
    var playerHp by remember { mutableStateOf(100) }
    var enemyHp by remember { mutableStateOf(100) }
    var log by remember { mutableStateOf("Welcome to Fantasy Conflict Reborn!") }

    fun attack(dmg: Int, targetEnemy: Boolean) {
        if (targetEnemy) {
            enemyHp = (enemyHp - dmg).coerceAtLeast(0)
            log = "You hit enemy for $dmg."
        } else {
            playerHp = (playerHp - dmg).coerceAtLeast(0)
            log = "Enemy hits you for $dmg."
        }
    }

    Scaffold(topBar = {
        CenterAlignedTopAppBar(title = { Text("Fantasy Conflict Reborn") })
    }) {
        Column(
            Modifier.fillMaxSize().padding(it).padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text("Prototype Battle", fontSize = 20.sp, fontWeight = FontWeight.SemiBold)
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("You: ${playerHp} HP")
                Text("Enemy: ${enemyHp} HP")
            }
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                Button(onClick = { attack((10..20).random(), true) }) { Text("Attack") }
                Button(onClick = { attack((5..15).random(), false) }) { Text("End Turn") }
            }
            Text(log)
            Spacer(Modifier.height(8.dp))
            if (playerHp == 0 || enemyHp == 0) {
                val msg = if (playerHp == 0) "Defeat!" else "Victory!"
                Text(msg, fontSize = 22.sp, fontWeight = FontWeight.Bold)
            }
        }
    }
}