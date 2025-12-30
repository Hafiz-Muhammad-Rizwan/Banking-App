// models/account_info.dart
class AccountInfo {
  final String accountNumber;
  final String accountType;
  final double balance;
  final DateTime createdAt;

  AccountInfo({
    required this.accountNumber,
    required this.accountType,
    required this.balance,
    required this.createdAt,

  });

  factory AccountInfo.fromJson(Map<String, dynamic> json) {
    return AccountInfo(
      accountNumber: json['accountNumber'] ?? '',
      accountType: json['accountType'] ?? '',
      balance: (json['balance'] as num?)?.toDouble() ?? 0.0,
      createdAt: DateTime.parse(json['createdAt'] ?? DateTime.now().toIso8601String()),

    );
  }
}