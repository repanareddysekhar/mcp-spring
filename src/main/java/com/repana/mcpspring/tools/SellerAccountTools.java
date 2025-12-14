package com.repana.mcpspring.tools;

import com.repana.mcpspring.entity.SellerAccount;
import com.repana.mcpspring.repository.SellerAccountRepo;
import lombok.RequiredArgsConstructor;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Tools enable models to interact with external systems -> querying dbs, calling apis
 * Each tool is identified by name and includes metadata describing schema
 * Tools in MCP are designed to be model-controlled, meaning that the language model can discover
 * and invoke tools automatically based on its contextual understanding and the user’s prompts.
 */

@Service
@RequiredArgsConstructor
public class SellerAccountTools {

    private final SellerAccountRepo sellerAccountRepo;

    @Tool(name = "Search Seller account by name", description = "Find all Seller Accounts by name")
    public String getAccountByName(@ToolParam(description = "Seller Account name") String name) {
        List<SellerAccount> sellerAccounts = sellerAccountRepo.findByName(name);
        StringBuilder res = new StringBuilder();
        sellerAccounts.forEach(sellerAccount -> {
            res.append(sellerAccount.getName()).append("\n");
        });
        return res.toString();
    }

    @Tool(name = "Search all Seller account by owner", description = "Find all Seller Accounts by owner")
    public String getAccountByOwner(@ToolParam(description = "Seller Account owner") String owner) {
        List<SellerAccount> sellerAccounts = sellerAccountRepo.findByOwner(owner);
        StringBuilder res = new StringBuilder();
        sellerAccounts.forEach(sellerAccount -> {
            res.append(sellerAccount.getName()).append("\n");
        });
        return res.toString();
    }
}
