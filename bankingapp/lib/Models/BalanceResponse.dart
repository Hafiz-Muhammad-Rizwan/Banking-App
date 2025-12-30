class BalanceModel {
  final double balance;

  BalanceModel({required this.balance});

  factory BalanceModel.fromJson(Map<String, dynamic> json) {
    return BalanceModel(
      balance: (json['balance'] as num).toDouble(),
    );
  }
}
