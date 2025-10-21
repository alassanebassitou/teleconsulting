package com.kymia.teleconsulting.domain.aggregate.response;

import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class TransactionResponse {

    private Long id;
    private String billingOperator;
    private String billingPhoneNumber;
    private Double price;
    private String paymentProof;
    private Date transactionDate;
    private ConsultationResponse consultation;
}
