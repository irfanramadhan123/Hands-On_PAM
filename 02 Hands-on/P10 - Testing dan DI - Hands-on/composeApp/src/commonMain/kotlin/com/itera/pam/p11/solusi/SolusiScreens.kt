package com.itera.pam.p11.solusi

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp


@Composable
fun Handson1ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 1: CounterTest")
        Text("File: commonTest/.../p11/solusi/CounterTest.kt")
        Text("3 test (increment, decrement di batas 0, reset) dengan pola Arrange-Act-Assert.")
    }
}

@Composable
fun Handson2ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 2: SessionLoggerTest")
        Text("File: commonTest/.../p11/solusi/SessionLoggerTest.kt")
        Text("FakeClockProvider memakai TimeSource by source, waktu dimajukan 5 detik secara manual.")
    }
}

@Composable
fun Handson3ScreenSolusi() {
    Column(modifier = Modifier.padding(16.dp)) {
        Text("Solusi 3: KoinModuleTest")
        Text("File: commonTest/.../p11/solusi/KoinModuleTest.kt")
        Text("startKoin { modules(appModule) }, lalu Counter dan SessionLogger di-inject dan dicek tidak null.")
    }
}
