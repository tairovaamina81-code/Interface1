package org.example.encryptable10;

public class MainEncryptable {
    public static void main(String[] args) {
        AES aes = new AES();
        RSA rsa = new RSA();

        String encrypted1 = aes.encrypt("Hello");
        System.out.println("Encrypted: " + encrypted1);
        System.out.println("Decrypted: " + aes.decrypt(encrypted1));

        String encrypted2 = rsa.encrypt("Java");
        System.out.println("Encrypted: " + encrypted2);
        System.out.println("Decrypted: " + rsa.decrypt(encrypted2));
    }
}
