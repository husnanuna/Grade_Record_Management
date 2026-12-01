package com.example.graderecordmanagement.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

import com.example.graderecordmanagement.ui.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForgotPasswordScreen(

    onBackToLogin: () -> Unit,

    onRecoverPassword: (String) -> Unit

) {

    var email by remember {
        mutableStateOf("")
    }

    Column(

        modifier = Modifier
            .fillMaxSize()
            .background(BackgroundPink),

        horizontalAlignment = Alignment.CenterHorizontally

    ) {

        // HEADER
        Box(

            modifier = Modifier
                .fillMaxWidth()
                .background(HotPink)
                .padding(vertical = 24.dp),

            contentAlignment = Alignment.Center

        ) {

            Text(

                text = "GRADE RECORD MANAGEMENT",

                color = BackgroundPink,

                fontSize = 22.sp,

                fontWeight = FontWeight.Bold,

                fontFamily = FontFamily.Serif
            )
        }

        Spacer(modifier = Modifier.height(140.dp))

        // LOCK ICON
        Text(
            text = "🔒",
            fontSize = 70.sp
        )

        Spacer(modifier = Modifier.height(10.dp))

        // TITLE
        Text(

            text = "Forgot Password",

            fontSize = 28.sp,

            fontWeight = FontWeight.Bold,

            color = Color.Black
        )

        Spacer(modifier = Modifier.height(30.dp))

        // EMAIL LABEL
        Text(

            text = "Email",

            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 30.dp),

            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = Modifier.height(5.dp))

        // EMAIL FIELD
        OutlinedTextField(

            value = email,

            onValueChange = {
                email = it
            },

            placeholder = {
                Text("e.g. ryan@gmail.com")
            },

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp),

            shape = RoundedCornerShape(30.dp),

            colors = OutlinedTextFieldDefaults.colors(

                focusedContainerColor = FieldBackground,

                unfocusedContainerColor = FieldBackground,

                focusedBorderColor = HotPink,

                unfocusedBorderColor = Color.LightGray
            )
        )

        Spacer(modifier = Modifier.height(20.dp))

        // SEND EMAIL BUTTON
        Button(

            onClick = {

                onRecoverPassword(email)
            },

            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .height(50.dp),

            shape = RoundedCornerShape(30.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = HotPink
            )

        ) {

            Text(

                text = "Send Email",
                fontSize = 15.sp,
                color = Color.Black,
                fontWeight = FontWeight.Bold
            )
        }

        Spacer(modifier = Modifier.height(10.dp))

        // BACK TO LOGIN
        TextButton(
            onClick = onBackToLogin
        ) {

            Text(

                text = "← Back to Login",
                color = Color.Blue,
                fontWeight = FontWeight.Bold
            )
        }
    }
}