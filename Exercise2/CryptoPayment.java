public class CryptoPayment implements PaymentProcessor {
        private String walletAddress;
        
        public CryptoPayment(String walletAddress) {
            this.walletAddress = walletAddress;
        }
        
        @Override
        public boolean processPayment(double amount) {
            System.out.println("Processing Crypto payment...");
            System.out.println("Wallet Address: " + maskWalletAddress(walletAddress));
            System.out.println("Amount: $" + amount);
            
            // Simulate success if wallet address is exactly 34 characters long
            if (walletAddress != null && walletAddress.length() == 34) {
                System.out.println("✓ Crypto payment approved!");
                return true;
            } else {
                System.out.println("✗ Crypto payment declined: Invalid wallet address (must be 34 characters)");
                System.out.println("  Current length: " + (walletAddress != null ? walletAddress.length() : 0));
                return false;
            }
        }
        
        private String maskWalletAddress(String address) {
            if (address != null && address.length() > 8) {
                return address.substring(0, 6) + "..." + address.substring(address.length() - 4);
            }
            return address != null ? address : "null";
        }
        
        @Override
        public String getPaymentMethodName() {
            return "Cryptocurrency";
        }
}
