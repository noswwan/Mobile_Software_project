package com.example.mobile_software_project

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material3.ExperimentalMaterial3Api

/**
 * 오답 노트를 보여주는 화면.
 * Scaffold를 사용해 상단바와 리스트 레이아웃 구성.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IncorrectScreen(
    incorrectList: List<IncorrectQuestion>, // 틀린 문제 목록
    onBack: () -> Unit                      // 뒤로가기 콜백
) {
    Scaffold(
        topBar = {
            // 상단 AppBar: 뒤로가기 버튼 + 제목
            TopAppBar(
                title = { Text("오답 노트") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Text("←") // 뒤로가기 표시
                    }
                }
            )
        }
    ) { paddingValues ->

        // 틀린 문제 목록을 보여주는 LazyColumn
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(horizontal = 16.dp),
            contentPadding = PaddingValues(top = 16.dp, bottom = 16.dp)
        ) {
            // 오답이 하나도 없을 때
            if (incorrectList.isEmpty()) {
                item {
                    Box(
                        modifier = Modifier.fillParentMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            "틀린 문제가 없습니다.",
                            style = MaterialTheme.typography.titleLarge
                        )
                    }
                }
            } else {
                // 오답 리스트가 있을 때 각 문제를 카드 형태로 표시
                items(incorrectList) { question ->
                    IncorrectQuestionCard(question = question)
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

/**
 * 단일 오답 문제를 카드 형태로 표현하는 컴포저블.
 */
@Composable
fun IncorrectQuestionCard(question: IncorrectQuestion) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(containerColor = Color.White)
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // 문제 내용
            Text(
                text = "문제: ${question.question}",
                style = MaterialTheme.typography.titleMedium,
                color = Color(0xFF333333),
                modifier = Modifier.padding(bottom = 8.dp)
            )

            Divider(color = Color.LightGray)
            Spacer(modifier = Modifier.height(8.dp))

            // 정답
            Text(
                text = "정답: ${question.correctAnswer}",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.primary
            )

            // 사용자가 선택한 오답
            Text(
                text = "선택한 답: ${question.selectedOption}",
                style = MaterialTheme.typography.bodyLarge,
                color = MaterialTheme.colorScheme.error,
                modifier = Modifier.padding(top = 4.dp)
            )
        }
    }
}
