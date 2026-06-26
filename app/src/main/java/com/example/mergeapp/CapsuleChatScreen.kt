package com.example.mergeapp

import android.os.Bundle
import android.view.Display
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.BottomAppBar
import androidx.compose.material3.BottomAppBarDefaults
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.ViewModel
import com.example.capsulechat.CapsuleItem
import com.example.capsulechat.CapsuleTag
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

@Composable
fun CapsuleChatScreen() {
    val capsuleList = listOf(
        CapsuleItem(
            id = 1,
            title = "just chatting",
            description = "Chat about anything and everything",
            imageId = R.drawable.capsulelogo1,
            members = 39,
            tags = listOf("chatting"),
            dateOfCreationUnix = 1677279110
        ),
        CapsuleItem(
            id = 2,
            title = "anime daily",
            description = "anime daily is the place to discuss",
            imageId = R.drawable.capsulelogo1,
            members = 26,
            tags = listOf("anime", "manga", "cosplay"),
            dateOfCreationUnix = 1708815110
        ),
        CapsuleItem(
            id = 3,
            title = "music and chill",
            description = "we share the best trending music",
            imageId = R.drawable.capsulelogo1,
            members = 23,
            tags = listOf("music", "cozy", "relax"),
            dateOfCreationUnix = 1740437510
        )
    )



    Scaffold(
        containerColor = Color(0xFF232323),
        topBar = {
            TopBarDisplay()
        },
        bottomBar = {
            BottomBarDisplay()
        }
    ) { innerPadding ->
        Column(
            verticalArrangement = Arrangement.Top,
            horizontalAlignment = Alignment.Start,
            modifier = Modifier
                .padding(innerPadding)
                .padding(top = 32.dp)
        ) {
            CapsuleTabRow()

            Box(modifier = Modifier.weight(1f)) {
                ChatCapsuleList(capsuleList)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopBarDisplay() {
    TopAppBar(
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Color(0xFF232323),
            titleContentColor = Color.White
        ),

        title = {
            Column(
                verticalArrangement = Arrangement.Top,
                horizontalAlignment = Alignment.Start,
                modifier = Modifier
                    .padding(top = 32.dp)
            ) {
                Text(
                    text = stringResource(id = R.string.capsules),
                    fontSize = 32.sp,
                    lineHeight = 32.sp,
                    fontWeight = FontWeight.Medium,
                )
            }
        }
    )
}

@Composable
private fun BottomBarDisplay() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(
                color = Color(0xFF292929),
                shape = RoundedCornerShape(
                    topStart = 48.dp,
                    topEnd = 48.dp,
                    bottomStart = 0.dp,
                    bottomEnd = 0.dp
                )
            )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 32.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.SpaceAround,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CreateBottomBarIcon(
                imageId = R.drawable.home,
                textLabelId = R.string.home
            )
            CreateBottomBarIcon(
                imageId = R.drawable.ic_diamond,
                textLabelId = R.string.capsules
            )
            CreateBottomBarIcon(
                imageId = R.drawable.ic_chat_bubble,
                textLabelId = R.string.chats
            )
            CreateBottomBarIcon(
                imageId = R.drawable.ic_profile,
                textLabelId = R.string.profile
            )
        }
    }
}

@Composable
private fun CreateBottomBarIcon(
    imageId: Int,
    textLabelId: Int
) {
    Column(
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = imageId),
            contentDescription = null,
            modifier = Modifier
                .size(25.dp),
            colorFilter = if (textLabelId == R.string.capsules) ColorFilter.tint(Color(0xFFFFB74D)) else ColorFilter.tint(Color.LightGray)
        )

        Text(
            text = stringResource(id = textLabelId),
            color = if (textLabelId == R.string.capsules) Color(0xFFFFB74D) else Color.LightGray,
            fontSize = 16.sp,
            lineHeight = 16.sp,
            fontWeight = FontWeight.SemiBold,
        )
    }
}

@Composable
private fun CapsuleTabRow() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(end = 16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .weight(1f)
        ) {
            CreateScrollableTagRow()
        }

        SearchIcon()
    }

}

@Composable
private fun CreateScrollableTagRow() {
    val initialTags = listOf(
        CapsuleTag(1, "Discovery", true),
        CapsuleTag(2, "Hot"),
        CapsuleTag(3, "New"),
        CapsuleTag(4, "#")
    )


    var tagList by remember { mutableStateOf(initialTags) }

    LazyRow(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp)
    ) {
        items(tagList) { tag ->
            val isSelectedItem = tag.isSelected

            Box(
                modifier = Modifier
                    .padding(horizontal = 6.dp)
                    .background(
                        color = if (isSelectedItem) Color(0xFFE5B15D) else Color(0xFF232323),
                        shape = RoundedCornerShape(10.dp)
                    )
                    .border(
                        width = if (isSelectedItem) 0.dp else 1.dp,
                        color = Color.DarkGray,
                        shape = RoundedCornerShape(10.dp)
                    )
                    .padding(horizontal = 15.dp, vertical = 12.dp)
                    .clickable {
                        tagList = tagList.map { it.copy(isSelected = it.id == tag.id) }
                    }


            ) {
                Text(
                    text = tag.label,
                    color = if (isSelectedItem) Color(0xFF232323) else Color.White,
                    fontSize = 16.sp,
                    lineHeight = 16.sp,
                    fontWeight = FontWeight.SemiBold,
                )
            }
        }
    }
}

@Composable
private fun SearchIcon() {
    Box(
        modifier = Modifier
            .background(
                color = Color(0xFF232323),
                shape = RoundedCornerShape(10.dp)
            )
            .border(
                width = 1.dp,
                color = Color.DarkGray,
                shape = RoundedCornerShape(10.dp)
            )
            .padding(horizontal = 11.dp, vertical = 9.dp)
            .clickable {

            }
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_search),
            contentDescription = null,
            modifier = Modifier
                .size(25.dp)
        )
    }
}

@Composable
private fun ChatCapsuleList(items: List<CapsuleItem>) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(items) { capsule ->
            CreateCapsuleCard(item = capsule)
        }
    }
}

@Composable
private fun CreateCapsuleCard(
    item: CapsuleItem
) {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .background(
                color = Color(0xFF232323),
                shape = RoundedCornerShape(25.dp)
            )
            .border(
                width = 1.dp,
                color = Color.DarkGray,
                shape = RoundedCornerShape(25.dp)
            )
            .padding(horizontal = 15.dp, vertical = 20.dp),
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            DisplayCapsuleLogo(item)

            Spacer(modifier = Modifier.size(12.dp))

            DisplayCapsuleMiddle(item)
        }

        Column(
            modifier = Modifier
                .align(Alignment.TopEnd),
            horizontalAlignment = Alignment.End
        ) {
            DisplayCapsuleEnd()
        }


    }
}

@Composable
private fun DisplayCapsuleLogo(
    item: CapsuleItem
) {
    Image(
        painter = painterResource(id = item.imageId),
        contentDescription = null,
        modifier = Modifier
            .size(80.dp)
            .clip(RoundedCornerShape(48.dp))
    )
}

@Composable
private fun DisplayCapsuleMiddle(
    item: CapsuleItem
) {
    Column(
        verticalArrangement = Arrangement.Top
    ) {
        Text(
            text = item.title,
            fontSize = 18.sp,
            lineHeight = 18.sp,
            fontWeight = FontWeight.Normal,
            color = Color.White
        )

        Spacer(modifier = Modifier.size(12.dp))

        DisplayCapsuleTags(item)

        Spacer(modifier = Modifier.size(12.dp))

        Text(
            text = item.description,
            fontSize = 12.sp,
            lineHeight = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color.Gray,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .width(175.dp)
        )
    }
}

@Composable
private fun DisplayCapsuleTags(
    capsuleItem: CapsuleItem
) {
    val allItems = listOf(capsuleItem.members.toString()) + capsuleItem.tags
    val rows = allItems.chunked(3)

    Column(
        verticalArrangement = Arrangement.spacedBy(4.dp),
        modifier = Modifier.width(185.dp)
    ) {
        rows.forEach { rowItems ->
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                rowItems.forEach { text ->
                    val isMember = text == capsuleItem.members.toString()
                    CreateChatTag(text, isMember)
                }
            }
        }
    }
}

@Composable
private fun DisplayCapsuleEnd() {
    Image(
        painter = painterResource(id = R.drawable.ic_more),
        contentDescription = null,
        modifier = Modifier
            .size(20.dp),
    )

    Spacer(modifier = Modifier.size(14.dp))

    Box(
        modifier = Modifier
            .background(
                color = Color(0xFFB4F571),
                shape = RoundedCornerShape(25.dp)
            )
            .padding(horizontal = 15.dp, vertical = 4.dp),
    ) {
        Text(
            text = stringResource(id = R.string.join),
            fontSize = 12.sp,
            lineHeight = 12.sp,
            fontWeight = FontWeight.SemiBold,
            color = Color(0xFF232323)
        )
    }
}

@Composable
private fun CreateChatTag(
    tagText: String,
    isMemberCount: Boolean = false,
) {
    Box(
        modifier = Modifier
            .background(
                color = Color(0xFF4A3926),
                shape = RoundedCornerShape(25.dp)
            )
            .padding(horizontal = 10.dp, vertical = 5.dp),
    ) {
        Row(
            horizontalArrangement = Arrangement.spacedBy(2.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = tagText,
                fontSize = 12.sp,
                lineHeight = 12.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFFFFB74D)
            )

            if (isMemberCount) {
                Image(
                    painter = painterResource(id = R.drawable.ic_people),
                    contentDescription = null,
                    modifier = Modifier
                        .size(15.dp),
                    colorFilter = ColorFilter.tint(Color(0xFFFFB74D))
                )
            }
        }
    }
}