package shop.demo;

import shop.model.Voucher;

public class VoucherDemo {
    public static void main(String[] args) {
        Voucher validVoucher = new Voucher.Builder("KOPIHEMAT20", 20)
                .minimumPurchase(50_000)
                .description("Diskon 20% khusus kopi")
                .build();
        System.out.println("Voucher sah: " + validVoucher.getCode() + " (" + validVoucher.getPercent() + "%)");

        try {
            Voucher invalidVoucher = new Voucher.Builder("DISKONBESAR", 75)
                    .build();
            System.out.println(invalidVoucher.getCode());
        } catch (IllegalStateException e) {
            System.out.println("Voucher ditolak: " + e.getMessage());
        }
    }
}