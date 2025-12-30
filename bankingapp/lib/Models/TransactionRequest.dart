
import 'package:decimal/decimal.dart';
enum TransactionType { TRANSFER, DEPOSIT, WITHDRAWAL }
enum TransactionStatus { SUCCESS, PENDING, FAILED }

class TransactionRequest {
  final String toAccountNumber;
  final Decimal amount;
  final String description;
  final TransactionType transactionType;
  final TransactionStatus status;

  TransactionRequest({
    required this.toAccountNumber,
    required this.amount,
    required this.description,
    this.transactionType = TransactionType.TRANSFER,
    this.status = TransactionStatus.SUCCESS,
  });

  Map<String, dynamic> toJson() {
    return {
      'toAccountNumber': toAccountNumber,
      'amount': amount.toString(),
      'description': description,
      'transactionType': transactionType.name,
      'status': status.name,
    };
  }
}