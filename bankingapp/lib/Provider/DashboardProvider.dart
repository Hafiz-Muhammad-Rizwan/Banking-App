// Provider/dashboard_provider.dart
import 'package:flutter/material.dart';
import 'package:flutter_secure_storage/flutter_secure_storage.dart';
import '/Models/AccountInfo.dart';
import '/Services/LoginService.dart';
import 'package:intl/intl.dart';

class DashboardProvider extends ChangeNotifier {
  AccountInfo? accountInfo;
  bool isLoading = true;
  String? errorMessage;

  final LoginService _authService = LoginService();
  final FlutterSecureStorage _storage = const FlutterSecureStorage();

  Future<void> fetchAccountInfo() async {
    isLoading = true;
    errorMessage = null;
    notifyListeners();

    final token = await _storage.read(key: 'jwt_token');

    if (token == null) {
      errorMessage = 'No token found. Please login again.';
      isLoading = false;
      notifyListeners();
      return;
    }

    final info = await _authService.getAccountInfo(token);

    if (info != null) {
      accountInfo = info;
    } else {
      errorMessage = 'Failed to load account info';
    }

    isLoading = false;
    notifyListeners();
  }
  // Get balance as a string
  // Used in some parts of the UI but recent it can not used in any screen
  Future<String?> getBalance()async{
    final token = await _storage.read(key: 'jwt_token');

    if (token == null) {
      return null;
    }

    final info = await _authService.getAccountInfo(token);

    if (info != null) {
      return info.balance.toString();
    } else {
      return null;
    }

  }

  String get formattedBalance {
    final formatter = NumberFormat.currency(locale: 'en_US', symbol: '\$');
    return formatter.format(accountInfo?.balance ?? 0);
  }


  String get formattedDate {
    if (accountInfo == null) return '';
    return DateFormat('MMM dd, yyyy').format(accountInfo!.createdAt);
  }
}