// services/transfer_service.dart
import 'dart:convert';
import 'package:bankingapp/Models/BalanceResponse.dart';
import 'package:http/http.dart' as http;
import 'package:flutter_secure_storage/flutter_secure_storage.dart';
import '/Models/TransactionRequest.dart';
import '/Models/TransactionResponse.dart';

class TransferService {
  static const String baseUrl = 'http://192.168.137.1:8080'; // Change to 10.0.2.2 for emulator
  static const String transferEndpoint = '/transactions/transfer';
  static const String balanceEndpoint = '/account/getaccountbalance';

  final FlutterSecureStorage _storage = const FlutterSecureStorage();

  Future<TransactionResponse?> transferMoney(TransactionRequest request) async {
    final token = await _storage.read(key: 'jwt_token');
    if (token == null) return null;

    final url = Uri.parse('$baseUrl$transferEndpoint');

    try {
      final response = await http.post(
        url,
        headers: {
          'Content-Type': 'application/json',
          'Authorization': 'Bearer $token',
        },
        body: jsonEncode(request.toJson()),
      );

      if (response.statusCode == 200 || response.statusCode == 201) {
        final json = jsonDecode(response.body);
        return TransactionResponse.fromJson(json);
      } else {
        throw Exception(
            jsonDecode(response.body)['message'] ?? 'Transfer failed');
      }
    } catch (e) {
      throw Exception('Network error: $e');
    }
  }

  // This Feature Unused now but may be used later
  Future<BalanceModel?> getAccountBalance() async {
    final token = await _storage.read(key: 'jwt_token');
    if (token == null) return null;

    final url = Uri.parse('$baseUrl$balanceEndpoint');

    try {
      final response = await http.post(
        url,
        headers: {
          'Content-Type': 'application/json',
          'Authorization': 'Bearer $token',
        },
      );

      if (response.statusCode == 200 || response.statusCode == 201) {
        return BalanceModel.fromJson(
          jsonDecode(response.body),
        );
      } else {
        throw Exception(
          jsonDecode(response.body)['message'] ?? 'Balance fetch failed',
        );
      }
    } catch (e) {
      throw Exception('Network error: $e');
    }
  }


}