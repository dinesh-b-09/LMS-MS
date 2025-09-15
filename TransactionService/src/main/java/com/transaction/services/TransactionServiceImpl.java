package com.transaction.services;

import com.transaction.dto.BookResponse;
import com.transaction.dto.IssueBookResponse;
import com.transaction.dto.LibraryCardResponse;
import com.transaction.entity.Transaction;
import com.transaction.exception.BookNotFoundException;
import com.transaction.exception.StudentNotFoundException;
import com.transaction.externalServices.BookFeignService;
import com.transaction.externalServices.LibraryCardFeignService;
import com.transaction.repo.TransactionRepo;
import com.transaction.transformer.TransactionTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class TransactionServiceImpl implements TransactionService
{
    @Autowired
    private TransactionRepo transactionRepo;

    @Autowired
    private LibraryCardFeignService libraryCardFeignService;

    @Autowired
    private BookFeignService bookFeignService;

    @Override
    public IssueBookResponse issueBook(int bookId, String studentEmail)
    {
        LibraryCardResponse libraryCardResponse = libraryCardFeignService.getStudentEmailAndCardNo(studentEmail);

        BookResponse bookResponse = bookFeignService.getBookNameAndAuthorName(bookId);



    //    String email = studentFeignService.getStudentEmail(studentEmail);
        String email = libraryCardResponse.getStudentEmail();


        //check if student is present or not
        if(email.isEmpty())
        {
            throw new StudentNotFoundException("Invalid student email !!");
        }


        // check if book is available or not
        if(bookId <= 0)
        {
            throw new BookNotFoundException("Invalid Book ID !!");
        }


//        // create transaction
         Transaction transaction = TransactionTransformer.prepareTransaction(bookResponse, libraryCardResponse);


//       save transaction
         Transaction savedTransaction = transactionRepo.save(transaction);
//
//        // update book
//        book.setIssued(true);
//        book.getTransactions().add(savedTransaction);
//
//        // card changes
//        student.getLibraryCard().getTransactions().add(savedTransaction);
//
//        Book savedBook = bookRepository.save(book);  // book and transaction
//        Student savedStudent = studentRepository.save(student);  // student and transaction
//
//        //  send an email
//        String text = "Hi! " + student.getName() + " The below book has been issued to you\n" +
//                book.getTitle() + " \nThis is the transaction number: "+savedTransaction.getTransactionNo();
//
//        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
//        simpleMailMessage.setFrom("dumyacc1233@gmail.com");
//        simpleMailMessage.setTo(student.getEmail());
//        simpleMailMessage.setSubject("Congrats!! Book Issued");
//        simpleMailMessage.setText(text);
//
//        javaMailSender.send(simpleMailMessage);
//
//
//
//        // prepare response
//        return TransactionTransformer.prepareResponse(savedStudent, savedBook, savedTransaction);
    }
}
