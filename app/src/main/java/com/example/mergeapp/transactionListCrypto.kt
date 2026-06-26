package com.example.mergeapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class TransactionStatus {
    Buying, Bought, Selling, Sold, Received, Sent
}

enum class CryptoCurrency(val symbol: String, val networkName: String) {
    ETH("ETH", "Ethereum"),
    SOL("SOL", "Solana"),
    USDT("USDT", "Tether")
}

data class Transaction(
    val status: TransactionStatus,
    val crypto: CryptoCurrency,
    val subCrypto : CryptoCurrency? = null,
    val amountCrypto: Double,
    val amountFiat: Double,
    val address: String? = null,
    val platform: String? = null,
    val date: String
)

@Composable
public fun TransactionListCrypto() {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF121212)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
        ) {
            CreateText(
                text = stringResource(id = R.string.transactions),
                textSize = 24.sp,
                fontWeight = FontWeight.Medium,
                modifier = Modifier
                    .padding(start = 16.dp, top = 48.dp, bottom = 16.dp, end = 0.dp)
            )

            TransactionHistory(TransactionData.transactions)
        }
    }
}

@Composable
fun TransactionHistory(transactions: List<Transaction>) {
    LazyColumn(modifier = Modifier.fillMaxSize()) {

        val grouped = transactions.groupBy { it.date }

        grouped.forEach { (date, items) ->
            item {
                Text(
                    text = date,
                    color = Color.Gray,
                    modifier = Modifier.padding(16.dp),
                    fontSize = 14.sp
                )
            }

            items(items) { tx ->
                CreateTransactionItem(tx)
            }
        }
    }
}

@Composable
fun CreateTransactionItem(transaction: Transaction) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        val iconId = when(transaction.crypto) {
            CryptoCurrency.ETH -> R.drawable.ethlogo
            CryptoCurrency.SOL -> R.drawable.sollogo
            CryptoCurrency.USDT -> R.drawable.usdtlogo
        }

        val subIconId = when(transaction.subCrypto) {
            CryptoCurrency.ETH -> R.drawable.ethlogo
            CryptoCurrency.SOL -> R.drawable.sollogo
            CryptoCurrency.USDT -> R.drawable.usdtlogo
            else -> iconId
        }

        Image(
            painter = painterResource(id = iconId),
            contentDescription = null,
            modifier = Modifier
                .size(40.dp)
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .padding(start = 12.dp)
        ) {
            val subtext = when {
                transaction.address != null -> {
                    val prefix = if (transaction.status == TransactionStatus.Received) "From" else "To"
                    "$prefix ${transaction.address}"
                }

                transaction.platform != null -> transaction.platform

                else -> "On ${transaction.crypto.networkName}"
            }

            CreateText(
                text = "${transaction.status} ${transaction.crypto.symbol}",
                fontWeight = FontWeight.Bold,
                textSize = 16.sp,
            )

            Spacer(modifier = Modifier.size(6.dp))

            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(4.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = subIconId),
                    contentDescription = null,
                    modifier = Modifier
                        .size(15.dp)
                )

                CreateText(
                    text = subtext,
                    color = Color.Gray,
                    textSize = 14.sp
                )
            }
        }

        Column(
            horizontalAlignment = Alignment.End
        ) {
            val amountFiatText = if (transaction.amountFiat >= 0) "+${transaction.amountFiat}" else "${transaction.amountFiat}"
            val amountCryptoText = if (transaction.amountCrypto >= 0) "+${transaction.amountCrypto}" else "${transaction.amountCrypto}"

            CreateText(
                text = "$amountFiatText US$",
                fontWeight = FontWeight.Bold,
                textSize = 16.sp,
            )

            Spacer(modifier = Modifier.size(6.dp))

            CreateText(
                text = "$amountCryptoText ${transaction.crypto.symbol}",
                color = Color.Gray,
                textSize = 14.sp
            )
        }
    }
}