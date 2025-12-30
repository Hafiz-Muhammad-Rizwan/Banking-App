// Provider/transfer_provider.dart
import 'package:flutter/material.dart';
import 'package:decimal/decimal.dart';
import '/Models/TransactionRequest.dart';
import '/Services/TransactionService.dart';
import '/Models/TransactionResponse.dart';

class TransferProvider extends ChangeNotifier {
  final TextEditingController toAccountController = TextEditingController();
  final TextEditingController amountController = TextEditingController();
  TransactionResponse? transactionResponse;

  String selectedDescription = 'Mess/Hostel Fees'; // Default
  final List<String> descriptions = [
    'Mess/Hostel Fees',
    'Food & Dining',
    'Shopping',
    'Education',
    'Family Support',
    'Bill Payment',
    'Others',
  ];

  bool isLoading = false;
  String? errorMessage;

  final TransferService _transferService = TransferService();
  final GlobalKey<FormState> formKey = GlobalKey<FormState>();

  void setDescription(String? value) {
    if (value != null) {
      selectedDescription = value;
      notifyListeners();
    }
  }

  Future<bool> transfer(BuildContext context) async {
    if (!formKey.currentState!.validate()) return false;

    isLoading = true;
    errorMessage = null;
    notifyListeners();

    try {
      final request = TransactionRequest(
        toAccountNumber: toAccountController.text.trim(),
        amount: Decimal.parse(amountController.text),
        description: selectedDescription,
      );

      final response = await _transferService.transferMoney(request);
      transactionResponse = response;

      if (response != null) {
        ScaffoldMessenger.of(context).showSnackBar(
          const SnackBar(
            content: Text('Transfer Successful! 🎉'),
            backgroundColor: Colors.green,
          ),
        );

        // Clear fields
        toAccountController.clear();
        amountController.clear();
        selectedDescription = descriptions[0];

        isLoading = false;
        notifyListeners();
        return true;
      }
    } catch (e) {
      errorMessage = "Transaction Failed due to Wrong Info";
    }

    isLoading = false;
    notifyListeners();
    return false;
  }

  @override
  void dispose() {
    toAccountController.dispose();
    amountController.dispose();
    super.dispose();
  }
}