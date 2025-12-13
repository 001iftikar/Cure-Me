package com.example.cureme.presentation.bottom_navigation.dashboard_screen

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.ExperimentalAnimationApi
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.cureme.domain.model.Appointment
import com.example.cureme.ui.theme.DarkGreen
import com.example.cureme.ui.theme.SkyBlue
import com.example.cureme.ui.theme.WarmOrange
import com.example.cureme.utils.toReadableTime
import kotlinx.coroutines.delay
import java.time.Instant

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun DashboardScreen() {
    var cardIndex by remember { mutableIntStateOf(0) }
    val name = "Usagi" // TODO: GET THE NAME FROM BACKEND
    val appointment = Appointment(
        start = Instant.now().toEpochMilli(),
        end = Instant.now().toEpochMilli(),
        appointmentId = 1
    )

    LaunchedEffect(Unit) {
        while (true) {
            delay(4_000L)
            cardIndex = (cardIndex + 1) % texts.size
        }
    }

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            Box(
                modifier = Modifier.fillMaxWidth(),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "Hello $name",
                    style = MaterialTheme.typography.titleLarge
                )
            }
            Box(
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .width(370.dp)
                    .height(150.dp),
                contentAlignment = Alignment.Center
            ) {
                AnimatedContent(
                    modifier = Modifier.fillMaxSize(),
                    targetState = texts[cardIndex],
                    transitionSpec = {
                        slideInHorizontally { it } + fadeIn() togetherWith
                                slideOutHorizontally { -it } + fadeOut()
                    },
                    label = "SlidingCard"
                ) { text ->
                    SlidingCard(
                        modifier = Modifier.fillMaxWidth(),
                        text = text
                    )
                }
            }

            BookedAppointment(
                modifier = Modifier.fillMaxWidth(),
                appointment = appointment
            )
            Spacer(Modifier.height(2.dp))
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                ElevatedCard(
                    colors = CardDefaults.elevatedCardColors(
                        containerColor = WarmOrange,
                        contentColor = Color.White
                    ),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(
                        text = "Did you know?",
                        style = MaterialTheme.typography.titleLarge,
                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 6.dp)
                    )
                }
            }

            LazyColumn(
                modifier = Modifier.fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(6.dp)
            ) {
                items(facts) {fact ->
                    FactItem(fact)
                }
            }
        }
    }
}


@Composable
private fun SlidingCard(
    modifier: Modifier = Modifier,
    text: String
) {
    ElevatedCard(
        modifier = modifier.padding(horizontal = 24.dp),
        colors = CardDefaults.elevatedCardColors(
            containerColor = SkyBlue
        )
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        )
        {
            Text(
                modifier = Modifier.padding(3.dp),
                text = text,
                style = MaterialTheme.typography.titleLarge,
                color = Color.White
            )
        }
    }
}

@Composable
private fun BookedAppointment(
    modifier: Modifier = Modifier,
    appointment: Appointment
) {
    Column(
        modifier = modifier
            .padding(horizontal = 16.dp)
            .clip(RoundedCornerShape(15.dp))
            .background(DarkGreen),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "You booked: ${appointment.start.toReadableTime()} to ${appointment.end.toReadableTime()}",
            fontWeight = FontWeight.SemiBold,
            color = Color.White,
            modifier = Modifier.padding(8.dp)
        )
    }
}

@Composable
private fun FactItem(
    text: String
) {
    ElevatedCard(
        colors = CardDefaults.elevatedCardColors(
            containerColor = Color.DarkGray,
            contentColor = Color.White
        )
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleMedium,
            modifier = Modifier.padding(9.dp, 6.dp)
        )
    }
}
private val texts = listOf(
    "Discount 10%",
    "Say my Name",
    "Some fact",
    "Some other fact",
    "hjkhjahdajhdahdadasdhasdkashdasdjasdakdhasjdhaksdhajksdhakdshasdsjkhkasdgasjdgashdgashdakdsdasda"
)

private val facts = listOf(
    "Some really asdhjkasjdasjkdajd adhaslkdjjasdjsakd sdhasjdaskjdhsa jsdhlskdjasad",
    "I do not know what I am writing akjdhskdhddfusakdhgbfg uhismd kjkshdgfca c;",
    "sdjkhsaud asudh asdhas kj das idis dd sdhadjsajdhsadhasdjhasjda sh asjdh sjdhasj dadsadaskd ",
    "An apple keeps a doctor away",
    "Djshdsaj sajdh asdshdsadh sadhasjd hasjdh sjadh jdhjsadh sjdhja dhsdhjsdhashdad",
    "KAJSDjsa dsa djsahdj sad sajdhsaj dasdh asjdh jsa ds dhsd jsdhsjad d  asdsdsad ",
    "I am too lazy to generate this via AI",
    "SAUhdasdsaid isdjsai dsa disiaod sdsdh sdhas d asdh sahdjsahd jad asdad\nsd hsadh asdh sdh asd hsdhsa dhasd"
)