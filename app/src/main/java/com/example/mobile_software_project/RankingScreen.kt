package com.example.mobile_software_project

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.unit.DpOffset

/**
 * 랭킹 화면:
 * - 전체 기록 또는 특정 주제별로 필터하여 랭킹을 노출한다.
 * - ViewModel에서 전달받은 rankingList, topics, selectedTopic을 기반으로 구성된다.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RankingScreen(
    rankingList: List<Pair<Int, QuizResult>>, // (순위, 결과) 구조
    topics: List<String>,                     // 기록에 존재하는 주제 목록
    selectedTopic: String,                    // 현재 선택된 필터
    onTopicSelected: (String) -> Unit,        // 필터 업데이트
    onBack: () -> Unit
) {
    // 선택된 주제에 따라 랭킹을 필터링해서 표시
    val filteredRanking = remember(rankingList, selectedTopic) {
        val filterTopic = if (selectedTopic == "전체" || selectedTopic.isEmpty()) "" else selectedTopic

        if (filterTopic.isEmpty()) rankingList
        else rankingList.filter { (_, result) -> result.topic == filterTopic }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("랭킹") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Text("←") // 뒤로가기
                    }
                }
            )
        }
    ) { paddingValues ->

        // 기록이 하나도 없을 때
        if (rankingList.isEmpty()) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "랭킹 데이터가 없습니다.",
                    style = MaterialTheme.typography.titleLarge
                )
            }
        } else {

            // 기록이 있을 경우: 필터 + 리스트 표시
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
                    .padding(horizontal = 16.dp),
            ) {
                // 상단 주제 필터 드롭다운
                TopicFilterDropdown(
                    topics = topics,
                    selectedTopic = selectedTopic,
                    onTopicSelected = onTopicSelected
                )

                Spacer(modifier = Modifier.height(16.dp))

                // 필터링된 랭킹 리스트
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues)
                        .padding(horizontal = 16.dp),
                    contentPadding = PaddingValues(vertical = 16.dp)
                ) {
                    itemsIndexed(filteredRanking) { index, item ->
                        val displayRank = index + 1
                        val result = item.second
                        RankingCard(rank = displayRank, result = result)
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            }
        }
    }
}

/**
 * 개별 랭킹 카드 구성:
 * - 순위, 주제, 점수, 날짜 등을 표시.
 */
@Composable
fun RankingCard(rank: Int, result: QuizResult) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // 순위 표시
            Text(
                text = "$rank",
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Color.Black,
                modifier = Modifier.width(40.dp)
            )

            Spacer(modifier = Modifier.width(16.dp))

            // 결과 정보
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = "${result.topic.uppercase()} 퀴즈",
                    fontSize = 16.sp,
                    color = Color(0xFF323A4B)
                )
                Text(
                    text = "점수: ${result.score} / ${result.totalQuestions}",
                    fontSize = 14.sp,
                    color = Color(0xFF6A90FF)
                )
                Text(
                    text = "날짜: ${result.date}",
                    fontSize = 12.sp,
                    color = Color.Gray
                )
            }
        }
    }
}

/**
 * 주제 필터 드롭다운 UI.
 * - "전체" 포함한 옵션 리스트 제공
 * - 선택 시 onTopicSelected 호출
 */
@Composable
fun TopicFilterDropdown(
    topics: List<String>,
    selectedTopic: String,
    onTopicSelected: (String) -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val topicOptions = listOf("전체") + topics
    val currentTopicName = if (selectedTopic.isEmpty()) "전체" else selectedTopic

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .wrapContentSize(Alignment.TopStart)
    ) {
        OutlinedButton(
            onClick = { expanded = true },
            modifier = Modifier.fillMaxWidth(),
            shape = RoundedCornerShape(8.dp)
        ) {
            Text(text = "주제: $currentTopicName")
            Icon(Icons.Filled.ArrowDropDown, contentDescription = "주제 선택")
        }

        DropdownMenu(
            expanded = expanded,
            onDismissRequest = { expanded = false },
            offset = DpOffset(0.dp, 8.dp)
        ) {
            topicOptions.forEach { topic ->
                DropdownMenuItem(
                    text = { Text(topic) },
                    onClick = {
                        onTopicSelected(if (topic == "전체") "" else topic)
                        expanded = false
                    }
                )
            }
        }
    }
}
