import 'package:flutter/material.dart';
import 'screens/home_screen.dart';

void main() {
  runApp(const ActuallyHereApp());
}

class ActuallyHereApp extends StatelessWidget {
  const ActuallyHereApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'actually-here',
      theme: ThemeData(primarySwatch: Colors.blue),
      home: const HomeScreen(),
    );
  }
}
