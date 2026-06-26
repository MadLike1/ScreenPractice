package com.example.mergeapp

object TransactionData {
    val transactions = listOf(
        // --- January 08, 2024 ---
        Transaction(
            status = TransactionStatus.Selling,
            crypto = CryptoCurrency.ETH,
            subCrypto = CryptoCurrency.ETH,
            amountCrypto = -0.0696,
            amountFiat = 19.00,
            date = "Jan 08, 2024"
        ),
        Transaction(
            status = TransactionStatus.Received,
            crypto = CryptoCurrency.USDT,
            subCrypto = CryptoCurrency.ETH,
            amountCrypto = 84.73,
            amountFiat = 84.73,
            address = "0xff32...7823",
            date = "Jan 08, 2024"
        ),
        Transaction(
            status = TransactionStatus.Buying,
            crypto = CryptoCurrency.ETH,
            subCrypto = CryptoCurrency.ETH,
            amountCrypto = 0.0696,
            amountFiat = 19.00,
            date = "Jan 08, 2024"
        ),

        // --- January 07, 2024 ---
        Transaction(
            status = TransactionStatus.Bought,
            crypto = CryptoCurrency.ETH,
            subCrypto = CryptoCurrency.ETH,
            amountCrypto = 0.0696,
            amountFiat = 19.00,
            platform = "Bank Transfer via DTR",
            date = "Jan 07, 2024"
        ),
        Transaction(
            status = TransactionStatus.Sent,
            crypto = CryptoCurrency.SOL,
            subCrypto = CryptoCurrency.SOL,
            amountCrypto = -0.96,
            amountFiat = -84.73,
            address = "0xff32...7823",
            date = "Jan 07, 2024"
        ),
        Transaction(
            status = TransactionStatus.Sold,
            crypto = CryptoCurrency.ETH,
            subCrypto = CryptoCurrency.ETH,
            amountCrypto = -0.0696,
            amountFiat = -20.00,
            platform = "Bank Transfer via DTR",
            date = "Jan 07, 2024"
        ),

        // --- January 06, 2024 ---
        Transaction(
            status = TransactionStatus.Received,
            crypto = CryptoCurrency.USDT,
            subCrypto = CryptoCurrency.ETH,
            amountCrypto = 84.73,
            amountFiat = 84.73,
            address = "0xff32...7823",
            date = "Jan 06, 2024"
        ),
        Transaction(
            status = TransactionStatus.Sent,
            crypto = CryptoCurrency.SOL,
            subCrypto = CryptoCurrency.SOL,
            amountCrypto = -0.96,
            amountFiat = -84.73,
            address = "0xff32...7823",
            date = "Jan 06, 2024"
        ),

        // --- January 05, 2024 ---
        Transaction(
            status = TransactionStatus.Buying,
            crypto = CryptoCurrency.ETH,
            subCrypto = CryptoCurrency.ETH,
            amountCrypto = -0.0696,
            amountFiat = 19.00,
            date = "Jan 05, 2024"
        ),
        Transaction(
            status = TransactionStatus.Received,
            crypto = CryptoCurrency.USDT,
            subCrypto = CryptoCurrency.ETH,
            amountCrypto = 84.73,
            amountFiat = 84.73,
            address = "0xff32...7823",
            date = "Jan 05, 2024"
        ),

        // --- January 04, 2024 ---
        Transaction(
            status = TransactionStatus.Sold,
            crypto = CryptoCurrency.ETH,
            subCrypto = CryptoCurrency.ETH,
            amountCrypto = 0.0696,
            amountFiat = 20.00,
            platform = "Bank Transfer via DTR",
            date = "Jan 04, 2024"
        ),
        Transaction(
            status = TransactionStatus.Sent,
            crypto = CryptoCurrency.SOL,
            subCrypto = CryptoCurrency.SOL,
            amountCrypto = 0.96,
            amountFiat = 84.73,
            address = "0xff32...7823",
            date = "Jan 04, 2024"
        ),

        // --- January 03, 2024 ---
        Transaction(
            status = TransactionStatus.Bought,
            crypto = CryptoCurrency.ETH,
            subCrypto = CryptoCurrency.ETH,
            amountCrypto = 0.0696,
            amountFiat = 19.00,
            platform = "Bank Transfer via DTR",
            date = "Jan 03, 2024"
        )
    )
}