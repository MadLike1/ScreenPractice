package com.example.mergeapp

import android.graphics.Paint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun CryptoBalanceScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFF1b1b1b))
    ) {
        BalanceDisplay()
    }

}

@Composable
private fun BalanceDisplay() {
    Column(
        verticalArrangement = Arrangement.Top,
        horizontalAlignment = Alignment.Start
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(350.dp)
                .background(
                    color = Color(0xFFd4e429),
                    shape = RoundedCornerShape(bottomStart = 32.dp, bottomEnd = 32.dp)
                )
        ) {
            Column(
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.Start,
                modifier = Modifier
                    .padding(vertical = 52.dp, horizontal = 24.dp)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.Start,
                ) {
                    CogIcon()

                    Spacer(modifier = Modifier.size(8.dp))

                    CreateText(
                        text = stringResource(id = R.string.username),
                        textSize = 16.sp,
                        color = Color(0xFF060700)
                    )

                    Spacer(modifier = Modifier.weight(1f))

                    QRCodeScanIcon()
                }

                BalanceTexts()

                Spacer(modifier = Modifier.size(22.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    modifier = Modifier
                        .fillMaxWidth()
                ) {
                    CreateActionButton(
                        text = stringResource(id = R.string.receive),
                        imageId = R.drawable.down_arrow
                    )
                    CreateActionButton(
                        text = stringResource(id = R.string.swap),
                        imageId = R.drawable.swap
                    )
                    CreateActionButton(
                        text = stringResource(id = R.string.send),
                        imageId = R.drawable.send
                    )
                    CreateActionButton(
                        text = stringResource(id = R.string.buy),
                        imageId = R.drawable.buy
                    )
                    CreateActionButton(
                        text = stringResource(id = R.string.sell),
                        imageId = R.drawable.sell
                    )
                }
            }
        }

        Column(
            verticalArrangement = Arrangement.spacedBy(18.dp),
            horizontalAlignment = Alignment.Start,
            modifier = Modifier
                .padding(22.dp)
        ) {
            CreateText(
                text = stringResource(id = R.string.otherassets),
                textSize = 18.sp,
                color = Color(0xFF81827d)
            )

            CreateAssetRow(
                mainText = stringResource(id = R.string.pol),
                subText = stringResource(id = R.string.polygon),
                imageId = R.drawable.pollogo,
                subImageId = R.drawable.pollogo,
                cryptoAmountText = stringResource(id = R.string.polamount),
                realValueAmountText = stringResource(id = R.string.polconvert)
            )

            CreateAssetRow(
                mainText = stringResource(id = R.string.eth),
                subText = stringResource(id = R.string.ethereum),
                imageId = R.drawable.ethlogo,
                subImageId = R.drawable.ethlogo,
                cryptoAmountText = stringResource(id = R.string.ethamount),
                realValueAmountText = stringResource(id = R.string.ethconvert)
            )

            CreateAssetRow(
                mainText = stringResource(id = R.string.eth),
                subText = stringResource(id = R.string.polygon),
                imageId = R.drawable.ethlogo,
                subImageId = R.drawable.pollogo,
                cryptoAmountText = stringResource(id = R.string.mixamount),
                realValueAmountText = stringResource(id = R.string.mixconvert)
            )

            CreateAssetRow(
                mainText = stringResource(id = R.string.usdt),
                subText = stringResource(id = R.string.ethereum),
                imageId = R.drawable.usdtlogo,
                subImageId = R.drawable.ethlogo,
                cryptoAmountText = stringResource(id = R.string.usdtamount),
                realValueAmountText = stringResource(id = R.string.usdtconvert)
            )
        }
    }
}

@Composable
fun CreateAssetRow(
    mainText: String,
    subText: String,
    imageId: Int,
    subImageId: Int,
    cryptoAmountText: String,
    realValueAmountText: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.Start
    ) {
        CreateCryptoIcon(
            imageId = imageId,
            subImageId = subImageId
        )

        Spacer(modifier = Modifier.size(8.dp))

        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalAlignment = Alignment.Start
        ) {
            CreateText(
                text = mainText,
                textSize = 18.sp,
                color = Color.White,
                fontWeight = FontWeight.Normal
            )

            CreateText(
                text = subText,
                textSize = 12.sp,
                color = Color(0xFF81827d),
                fontWeight = FontWeight.Normal
            )
        }

        Spacer(modifier = Modifier.weight(1f))

        Column(
            verticalArrangement = Arrangement.spacedBy(4.dp),
            horizontalAlignment = Alignment.End
        ) {
            CreateText(
                text = cryptoAmountText,
                textSize = 18.sp,
                color = Color.White,
                fontWeight = FontWeight.Normal
            )

            CreateText(
                text = realValueAmountText,
                textSize = 12.sp,
                color = Color(0xFF81827d),
                fontWeight = FontWeight.Normal
            )
        }
    }
}

@Composable
fun CreateCryptoIcon(
    imageId: Int,
    subImageId: Int
) {
    Box(
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = imageId),
            contentDescription = null,
            modifier = Modifier.size(45.dp),
        )

        Box(
            modifier = Modifier
                .offset(x = 15.dp, y = 15.dp)
                .size(23.dp)
                .clip(CircleShape)
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = subImageId),
                contentDescription = null,
                modifier = Modifier.size(20.dp),
            )
        }
    }
}

@Composable
fun CreateActionButton(
    text: String,
    imageId: Int
) {

    Column(
        verticalArrangement = Arrangement.spacedBy(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(RoundedCornerShape(16.dp))
                .background(Color(0xFFeaf493)),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = imageId),
                colorFilter = ColorFilter.tint(Color.DarkGray),
                contentDescription = null,
                modifier = Modifier.size(25.dp),
            )
        }

        CreateText(
            text = text,
            textSize = 12.sp,
            color = Color(0xFF060700),
            fontWeight = FontWeight.Medium
        )

    }
}

@Composable
fun BalanceTexts() {
    Spacer(modifier = Modifier.size(22.dp))

    CreateText(
        text = stringResource(id = R.string.yourbalance),
        textSize = 12.sp,
        color = Color(0xFF060700),
        fontWeight = FontWeight.Medium
    )

    Spacer(modifier = Modifier.size(4.dp))

    CreateText(
        text = stringResource(id = R.string.balancenumber),
        textSize = 48.sp,
        color = Color(0xFF060700),
        fontWeight = FontWeight.SemiBold
    )
}

@Composable
fun CogIcon() {
    Box() {
        Box(
            modifier = Modifier
                .size(50.dp)
                .clip(CircleShape)
                .border(
                    border = BorderStroke(width = 2.dp, color = Color(0xFFacbd0f)),
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = R.drawable.cog),
                colorFilter = ColorFilter.tint(Color.DarkGray),
                contentDescription = null,
                modifier = Modifier.size(20.dp),
            )
        }

        Box(
            modifier = Modifier
                .size(16.dp)
                .align(Alignment.TopEnd)
                .background(Color.Red, shape = CircleShape)
                .border(2.dp, Color(0xFFd4e429), CircleShape)
        )
    }
}

@Composable
fun QRCodeScanIcon() {
    Box(
        modifier = Modifier
            .size(50.dp)
            .clip(CircleShape)
            .border(
                border = BorderStroke(width = 2.dp, color = Color(0xFFacbd0f)),
                shape = CircleShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(id = R.drawable.qr_code_scan),
            colorFilter = ColorFilter.tint(Color.DarkGray),
            contentDescription = null,
            modifier = Modifier.size(20.dp),
        )
    }
}