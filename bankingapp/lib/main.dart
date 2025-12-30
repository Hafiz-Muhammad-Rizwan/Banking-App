import 'package:bankingapp/Provider/DashboardProvider.dart';
import 'package:bankingapp/Provider/LoginProvider.dart';
import 'package:bankingapp/Provider/SignUpProvider.dart';
import 'package:bankingapp/Screens/SignUpPage.dart';
import 'package:flutter/material.dart';
import 'package:provider/provider.dart';
import 'Provider/TransactionProvider.dart';

void main() {

  runApp(
    MultiProvider(
        providers: [
      ChangeNotifierProvider(create: (_) => SignUpProvider()),
      ChangeNotifierProvider(create: (_)=>LoginProvider()),
      ChangeNotifierProvider(create: (_)=>DashboardProvider()) ,
      ChangeNotifierProvider(create: (_)=>TransferProvider()),
    ],
      child: const MyApp(),
    ),

  );
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Flutter Demo',
      theme: ThemeData(
        primarySwatch: Colors.blue,
      ),
      home: SignUpPage(),
    );
  }

}
