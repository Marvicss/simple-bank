package com.simple_bank.src.modules.wallet;


import com.simple_bank.src.modules.transaction.Transaction;
import com.simple_bank.src.modules.wallet.DTO.WalletTransferDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/wallet")
public class WalletController {

    private final WalletService walletService;

    public WalletController(WalletService walletService){
        this.walletService = walletService;
    }

    @PostMapping("/")
    public ResponseEntity<Wallet> create(@RequestBody Wallet wallet){
        Wallet createdWallet = walletService.create(wallet);
        return ResponseEntity.ok(createdWallet);
    }

    @PostMapping("/transfer")
    public ResponseEntity<Transaction> transfer(@RequestBody WalletTransferDTO walletTranfer) throws Exception {
        Transaction transfer = walletService.transfer(walletTranfer.payer(), walletTranfer.payee(), walletTranfer.amount());
        return ResponseEntity.ok(transfer);
    }

}
