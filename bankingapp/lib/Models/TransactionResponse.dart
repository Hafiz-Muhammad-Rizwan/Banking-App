// models/transfer_response.dart
import 'package:decimal/decimal.dart';
enum TransactionType { TRANSFER, DEPOSIT, WITHDRAWAL }
enum TransactionStatus { SUCCESS, PENDING, FAILED }

class TransactionResponse {
  final int fromAccountId;
  final int toAccountId;
  final Decimal amount;
  final TransactionType transactionType;
  final TransactionStatus status;
  final String description;
  final DateTime createdAt;

  TransactionResponse({
    required this.fromAccountId,
    required this.toAccountId,
    required this.amount,
    required this.transactionType,
    required this.status,
    required this.description,
    required this.createdAt,
  });

  factory TransactionResponse.fromJson(Map<String, dynamic> json) {
    return TransactionResponse(
      fromAccountId: json['fromAccountId'] ?? 0,
      toAccountId: json['toAccountId'] ?? 0,
      amount: Decimal.parse(json['amount'].toString()),
      transactionType: TransactionType.values.firstWhere(
            (e) => e.name == json['transactionType'],
        orElse: () => TransactionType.TRANSFER,
      ),
      status: TransactionStatus.values.firstWhere(
            (e) => e.name == json['status'],
        orElse: () => TransactionStatus.SUCCESS,
      ),
      description: json['description'] ?? '',
      createdAt: DateTime.parse(json['createdAt']),
    );
  }
}