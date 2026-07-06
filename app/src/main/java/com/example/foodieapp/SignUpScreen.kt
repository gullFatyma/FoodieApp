package com.example.foodieapp


import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SignUpScreen(navController: NavController) {
    var texts=listOf(
        "login",
        "SignUp"
    )
    var Selected by rememberSaveable {
        mutableStateOf(1)
    }
    var email by rememberSaveable {
        mutableStateOf("Dosamarvis@gmail.com")
    }

    var password by rememberSaveable {
        mutableStateOf("12345678")
    }
    var name by rememberSaveable {
        mutableStateOf("Fatima")
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {


        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(300.dp).shadow(15.dp)
                .background(
                    Color.White,
                    RoundedCornerShape(bottomStart = 35.dp, bottomEnd = 35.dp),
                ),

            contentAlignment = Alignment.TopCenter
        ) {

            Column(
                modifier = Modifier.fillMaxWidth(0.8f),
                verticalArrangement = Arrangement.Bottom,

                ) {
                Spacer(modifier = Modifier.height(50.dp))

                Image(
                    painter = painterResource(R.drawable.inner),
                    contentDescription = null,
                    modifier = Modifier.size(130.dp).align(Alignment.CenterHorizontally),
                )

                Spacer(modifier = Modifier.height(80.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically

                ) {
                    texts.forEachIndexed { index, text ->

                        Column(
                            horizontalAlignment = Alignment.CenterHorizontally,
                            modifier = Modifier.clickable {
                                Selected= index
                                if(Selected==1){
                                    navController.navigate(Routes.Login)
                                }
                            }
                        ){
                            Text(
                                text = text,
                                fontFamily = FontFamily.SansSerif,
                                color= Color.Black,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.SemiBold
                            )

                            Spacer(modifier = Modifier.height(6.dp))

                            if (Selected== index) {

                                HorizontalDivider(
                                    modifier = Modifier.width(55.dp),
                                    thickness = 3.dp,
                                    color = Color(0xFFFA4A0C)
                                )

                            }


                        }

                    }
                }
            }
        }
        Spacer(modifier = Modifier.height(50.dp))


        TextField(

            value = name,

            onValueChange = {
                email = it
            },

            label = {
                Text("Name")
            },

            modifier = Modifier.fillMaxWidth(0.82f),
            colors = TextFieldDefaults.colors(

                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,

                focusedIndicatorColor = Color.Gray,
                unfocusedIndicatorColor = Color.Black

            )

        )


        Spacer(modifier = Modifier.height(50.dp))


        TextField(

            value = email,

            onValueChange = {
                email = it
            },

            label = {
                Text("Email address")
            },

            modifier = Modifier.fillMaxWidth(0.82f),
            colors = TextFieldDefaults.colors(

                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,

                focusedIndicatorColor = Color.Gray,
                unfocusedIndicatorColor = Color.Black

            )

        )

        Spacer(modifier = Modifier.height(22.dp))

        TextField(

            value = password,

            onValueChange = {
                password = it
            },

            label = {
                Text("Password")
            },

            visualTransformation = PasswordVisualTransformation(),

            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),

            modifier = Modifier.fillMaxWidth(0.82f),

            colors = TextFieldDefaults.colors(

                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,

                focusedIndicatorColor = Color.Gray,
                unfocusedIndicatorColor = Color.Black

            )

        )
        Spacer(modifier = Modifier.height(22.dp))

        TextField(

            value = password,

            onValueChange = {
                password = it
            },

            label = {
                Text("Confirm Password")
            },

            visualTransformation = PasswordVisualTransformation(),

            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password
            ),

            modifier = Modifier.fillMaxWidth(0.82f),

            colors = TextFieldDefaults.colors(

                focusedContainerColor = Color.White,
                unfocusedContainerColor = Color.White,

                focusedIndicatorColor = Color.Gray,
                unfocusedIndicatorColor = Color.Black

            )

        )



        Spacer(modifier = Modifier.height(12.dp))

        Text(
            text = "  Need Help?",
            color = Color(0xFFFF4B3A),
            modifier = Modifier
                .align(Alignment.Start)
                .padding(start = 40.dp)
        )

        Spacer(modifier = Modifier.weight(0.2f))

        Button(

            onClick = {
                navController.navigate(Routes.Home)
            },

            modifier = Modifier
                .fillMaxWidth(0.8f)
                .height(58.dp),

            shape = RoundedCornerShape(30.dp),

            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFFFF4B3A)
            )

        ) {

            Text(
                "Confirm",
                fontWeight = FontWeight.Bold,
                color = Color.White
            )

        }

        Spacer(modifier = Modifier.height(60.dp))
    }
}
