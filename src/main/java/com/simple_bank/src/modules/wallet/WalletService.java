package com.simple_bank.src.modules.wallet;

import com.simple_bank.enumerate.CustomerRoleEnum;
import com.simple_bank.src.modules.customer.Customer;
import com.simple_bank.src.modules.customer.CustomerService;
import com.simple_bank.src.modules.customer.DTO.CustomerResponseDTO;
import com.simple_bank.src.modules.transaction.Transaction;
import com.simple_bank.src.modules.transaction.TransactionService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;

@Service
public class WalletService {

    private final WalletRepository walletRepository;
    private final TransactionService transactionService;
    private final CustomerService customerService;

    public WalletService(WalletRepository walletRepository, TransactionService transactionService, CustomerService customerService){
        this.walletRepository = walletRepository;
        this.transactionService = transactionService;
        this.customerService = customerService;
    }

    public Wallet create(Wallet wallet){
        return walletRepository.save(wallet);
    }

    public Wallet findById(Long id){
        return walletRepository.findById(id).orElseThrow(()-> new EntityNotFoundException("Wallet not found"));
    }

    private void plusBalance(BigDecimal amount, Wallet wallet){
        BigDecimal newBalance = wallet.getBalance().add(amount);
        wallet.setBalance(newBalance);
        walletRepository.save(wallet);
    }

    private void subtractBalance(BigDecimal amount, Wallet wallet){
        BigDecimal newBalance = wallet.getBalance().subtract(amount);
        wallet.setBalance(newBalance);
        walletRepository.save(wallet);
    }

    public Wallet findByCustomerId(Long customerId){
        return walletRepository.findByCustomer_id(customerId);
    }

    @Transactional
    public Transaction transfer(Long  payerId, Long payeeId, BigDecimal amount) throws Exception {
        Customer payee = customerService.findById(payeeId);

        if(payee.getRole() == CustomerRoleEnum.SELLER){
            throw new Exception("Payee can not receive transfer");
        }
        Customer payer = customerService.findById(payerId);
        Wallet payerWallet = this.findByCustomerId(payerId);

        if(payerWallet.getBalance().compareTo(amount) < 0){
            throw new Exception("Payer has insufficient funds");
        }

        Wallet payeeWallet = this.findByCustomerId(payeeId);

        this.plusBalance(amount, payeeWallet);
        this.subtractBalance(amount, payerWallet);

        Transaction transaction = new Transaction();
        transaction.setPayee(payee);
        transaction.setPayer(payer);
        transaction.setValue(amount);

        return transactionService.create(transaction);

    }
}
