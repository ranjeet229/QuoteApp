////package com.example.second_compose.login
////
////import androidx.compose.foundation.background
////import androidx.compose.foundation.layout.*
////import androidx.compose.foundation.shape.CircleShape
////import androidx.compose.foundation.shape.RoundedCornerShape
////import androidx.compose.material.icons.Icons
////import androidx.compose.material.icons.filled.AccountCircle
////import androidx.compose.material3.*
////import androidx.compose.runtime.*
////import androidx.compose.ui.Alignment
////import androidx.compose.ui.Modifier
////import androidx.compose.ui.graphics.Brush
////import androidx.compose.ui.graphics.Color
////import androidx.compose.ui.text.font.FontWeight
////import androidx.compose.ui.text.input.PasswordVisualTransformation
////import androidx.compose.ui.text.style.TextAlign
////import androidx.compose.ui.tooling.preview.Preview
////import androidx.compose.ui.unit.dp
////import androidx.compose.ui.unit.sp
////
////@OptIn(ExperimentalMaterial3Api::class)
////@Composable
////fun LoginScreen() {
////    Box(
////        modifier = Modifier
////            .fillMaxSize()
////            .background(
////                brush = Brush.verticalGradient(
////                    colors = listOf(
////                        Color(0xFF00FFFF),
////                        Color(0xFFE3E3E3)
////                    )
////                )
////            ),
////        contentAlignment = Alignment.TopCenter
////    ) {
////        Column(
////            horizontalAlignment = Alignment.CenterHorizontally,
////            modifier = Modifier.fillMaxSize()
////        ) {
////            Spacer(modifier = Modifier.height(80.dp))
////            Text(
////                text = "RUN ROUTE FINDER",
////                fontSize = 20.sp,
////                fontWeight = FontWeight.Bold,
////                color = Color.White
////            )
////            Text(
////                text = "LOGIN",
////                fontSize = 18.sp,
////                color = Color.White,
////                modifier = Modifier.padding(top = 8.dp, bottom = 40.dp)
////            )
////
////            Card(
////                modifier = Modifier
////                    .fillMaxWidth()
////                    .padding(horizontal = 24.dp),
////                shape = RoundedCornerShape(24.dp),
////                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
////            ) {
////                Column(
////                    horizontalAlignment = Alignment.CenterHorizontally,
////                    modifier = Modifier.padding(24.dp)
////                ) {
////                    // Profile icon
////                    Box(
////                        modifier = Modifier
////                            .size(80.dp)
////                            .background(Color(0xFF00FFFF), shape = CircleShape),
////                        contentAlignment = Alignment.Center
////                    ) {
////                        Icon(
////                            imageVector = Icons.Filled.AccountCircle,
////                            contentDescription = null,
////                            tint = Color.White,
////                            modifier = Modifier.size(60.dp)
////                        )
////                    }
////
////                    Spacer(modifier = Modifier.height(24.dp))
////
////                    var username by remember { mutableStateOf("") }
////                    var password by remember { mutableStateOf("") }
////
////                    OutlinedTextField(
////                        value = username,
////                        onValueChange = { username = it },
////                        label = { Text("Username") },
////                        modifier = Modifier.fillMaxWidth()
////                    )
////
////                    Spacer(modifier = Modifier.height(16.dp))
////
////                    OutlinedTextField(
////                        value = password,
////                        onValueChange = { password = it },
////                        label = { Text("Password") },
////                        visualTransformation = PasswordVisualTransformation(),
////                        modifier = Modifier.fillMaxWidth()
////                    )
////
////                    Spacer(modifier = Modifier.height(24.dp))
////
////                    Button(
////                        onClick = { /* TODO: handle login */ },
////                        modifier = Modifier
////                            .fillMaxWidth()
////                            .height(48.dp),
////                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF333333))
////                    ) {
////                        Text("Login", color = Color.White)
////                    }
////
////                    Spacer(modifier = Modifier.height(16.dp))
////
////                    Row(
////                        horizontalArrangement = Arrangement.Center,
////                        verticalAlignment = Alignment.CenterVertically
////                    ) {
////                        Text(
////                            text = "Don’t have an account?",
////                            color = Color.Gray
////                        )
////                        TextButton(onClick = { /* TODO: Sign up */ }) {
////                            Text("Sign Up", color = Color(0xFF00FFFF))
////                        }
////                    }
////                }
////            }
////        }
////    }
////}
////
////@Preview(showBackground = true, showSystemUi = true)
////@Composable
////fun LoginScreenPreview() {
////    MaterialTheme {
////        LoginScreen()
////    }
////}
//package com.example.second_compose.login
//
//import androidx.compose.foundation.background
//import androidx.compose.foundation.layout.*
//import androidx.compose.foundation.shape.CircleShape
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.filled.AccountCircle
//import androidx.compose.material3.*
//import androidx.compose.runtime.*
//import androidx.compose.ui.Alignment
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.graphics.Brush
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.text.font.FontWeight
//import androidx.compose.ui.text.input.PasswordVisualTransformation
//import androidx.compose.ui.text.style.TextAlign
//import androidx.compose.ui.tooling.preview.Preview
//import androidx.compose.ui.unit.dp
//import androidx.compose.ui.unit.sp
//
//@OptIn(ExperimentalMaterial3Api::class)
//@Composable
//fun LoginScreen() {
//    Box(
//        modifier = Modifier
//            .fillMaxSize()
//            .background(
//                Brush.sweepGradient(
//                    colors = listOf(
//                        Color(0xFFffffff),
//                        Color(0xFFE3E3E3)
//                    )
//                )
//            ),
//        contentAlignment = Alignment.TopCenter
//    ) {
//        Column(
//            horizontalAlignment = Alignment.CenterHorizontally,
//            modifier = Modifier.fillMaxSize()
//        ) {
//            Spacer(modifier = Modifier.height(80.dp))
//            Text(
//                text = "RUN ROUTE FINDER",
//                fontSize = 20.sp,
//                fontWeight = FontWeight.Bold,
//                color = Color.Black
//            )
//            Text(
//                text = "LOGIN",
//                fontSize = 18.sp,
//                color = Color.Black,
//                modifier = Modifier.padding(top = 8.dp, bottom = 40.dp)
//            )
//
//            Card(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(horizontal = 24.dp),
//                shape = RoundedCornerShape(24.dp),
//                elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
//            ) {
//                Column(
//                    horizontalAlignment = Alignment.CenterHorizontally,
//                    modifier = Modifier.padding(24.dp)
//                ) {
//                    // Profile icon
//                    Box(
//                        modifier = Modifier
//                            .size(80.dp)
//                            .background(Color(0xFF0E0E0E), shape = CircleShape),
//                        contentAlignment = Alignment.Center
//                    ) {
//                        Icon(
//                            imageVector = Icons.Filled.AccountCircle,
//                            contentDescription = null,
//                            tint = Color.White,
//                            modifier = Modifier.size(60.dp)
//                        )
//                    }
//
//                    Spacer(modifier = Modifier.height(24.dp))
//
//                    var username by remember { mutableStateOf("") }
//                    var password by remember { mutableStateOf("") }
//
//                    OutlinedTextField(
//                        value = username,
//                        onValueChange = { username = it },
//                        label = { Text("Username") },
//                        modifier = Modifier.fillMaxWidth()
//                    )
//
//                    Spacer(modifier = Modifier.height(16.dp))
//
//                    OutlinedTextField(
//                        value = password,
//                        onValueChange = { password = it },
//                        label = { Text("Password") },
//                        visualTransformation = PasswordVisualTransformation(),
//                        modifier = Modifier.fillMaxWidth()
//                    )
//
//                    Spacer(modifier = Modifier.height(24.dp))
//
//                    Button(
//                        onClick = { /* TODO: handle login */ },
//                        modifier = Modifier
//                            .fillMaxWidth()
//                            .height(48.dp),
//                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF333333))
//                    ) {
//                        Text("Login", color = Color.White)
//                    }
//
//                    Spacer(modifier = Modifier.height(16.dp))
//
//                    Row(
//                        horizontalArrangement = Arrangement.Center,
//                        verticalAlignment = Alignment.CenterVertically
//                    ) {
//                        Text(
//                            text = "Don’t have an account?",
//                            color = Color.Gray
//                        )
//                        TextButton(onClick = { /* TODO: Sign up */ }) {
//                            Text("Sign Up", color = Color(0xFF000000))
//                        }
//                    }
//                }
//            }
//        }
//    }
//}
//
//@Preview(showBackground = true, showSystemUi = true)
//@Composable
//fun LoginScreenPreview() {
//    MaterialTheme {
//        LoginScreen()
//    }
//}
