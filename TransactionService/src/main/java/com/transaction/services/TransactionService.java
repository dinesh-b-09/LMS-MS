package com.transaction.services;

import com.transaction.dto.IssueBookResponse;

public interface TransactionService
{
    IssueBookResponse issueBook(int bookId, String studentEmail);
}
