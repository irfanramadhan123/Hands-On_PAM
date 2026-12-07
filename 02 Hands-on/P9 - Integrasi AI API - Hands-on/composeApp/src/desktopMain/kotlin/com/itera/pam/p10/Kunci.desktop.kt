package com.itera.pam.p10

actual fun kunciGemini(): String = System.getenv("GEMINI_API_KEY") ?: ""
