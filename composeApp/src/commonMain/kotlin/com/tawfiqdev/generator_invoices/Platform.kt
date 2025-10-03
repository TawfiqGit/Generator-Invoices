package com.tawfiqdev.generator_invoices

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform