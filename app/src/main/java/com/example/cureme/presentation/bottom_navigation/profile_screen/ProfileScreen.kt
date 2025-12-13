package com.example.cureme.presentation.bottom_navigation.profile_screen

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.cureme.R
import com.example.cureme.domain.model.Gender
import com.example.cureme.domain.model.User
import com.example.cureme.ui.theme.ProfileCardGradientBackground

@Composable
fun ProfileScreen() {
    val user = User(
        name = "Daniel",
        age = "23",
        bloodGroup = "O+",
        sex = Gender.Male
    )

    Surface(
        modifier = Modifier.fillMaxSize()
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally,

            ) {
            ProfileCard(
                user
            )
        }
    }

}

@Composable
private fun ProfileCard(
    user: User,
    textColor: Color = Color.White
) {
    ElevatedCard(
        modifier = Modifier
            .padding(40.dp)
            .fillMaxWidth()
            .size(150.dp)

    ) {
        Row(
            modifier = Modifier.fillMaxWidth()
        ) {
            Box(
                modifier = Modifier.size(128.dp),
                contentAlignment = Alignment.Center
            ) {
                AsyncImage(
                    model = R.drawable.user_dp,
                    contentDescription = "Profile Picture",
                    contentScale = ContentScale.Crop
                )
            }

            Column(
                modifier = Modifier
                    .background(brush = Brush.horizontalGradient(colors = ProfileCardGradientBackground))
                    .fillMaxSize()
                    .padding(12.dp),
                horizontalAlignment = Alignment.Start,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {

                Text(
                    text = user.name,
                    style = MaterialTheme.typography.titleLarge,
                    color = textColor
                )

                Text(
                    text = "Age: ${user.age}",
                    color = textColor
                )
                Text(
                    text = "Sex: ${user.sex}",
                    color = textColor
                )
                user.bloodGroup?.let {
                    Text(
                        text = "Blood type: $it",
                        color = textColor
                    )
                }
            }
        }
    }
}



















