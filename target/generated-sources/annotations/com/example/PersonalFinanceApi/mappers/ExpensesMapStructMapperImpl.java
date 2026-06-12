package com.example.PersonalFinanceApi.mappers;

import com.example.PersonalFinanceApi.Dtos.ExpensesCardDto;
import com.example.PersonalFinanceApi.Dtos.ExpensesDto;
import com.example.PersonalFinanceApi.models.Expenses;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-12T22:37:46+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.11 (Microsoft)"
)
@Component
public class ExpensesMapStructMapperImpl implements ExpensesMapStructMapper {

    @Override
    public Expenses toEntity(ExpensesDto item) {
        if ( item == null ) {
            return null;
        }

        Expenses expenses = new Expenses();

        expenses.setId( item.getId() );
        expenses.setUserId( item.getUserId() );
        expenses.setExpenses( item.getExpenses() );
        expenses.setPurpose( item.getPurpose() );
        expenses.setCategory( item.getCategory() );
        expenses.setDate( item.getDate() );

        return expenses;
    }

    @Override
    public ExpensesDto toDto(Expenses item) {
        if ( item == null ) {
            return null;
        }

        ExpensesDto expensesDto = new ExpensesDto();

        expensesDto.setId( item.getId() );
        expensesDto.setUserId( item.getUserId() );
        expensesDto.setExpenses( item.getExpenses() );
        expensesDto.setPurpose( item.getPurpose() );
        expensesDto.setCategory( item.getCategory() );
        expensesDto.setDate( item.getDate() );

        return expensesDto;
    }

    @Override
    public ExpensesCardDto toCardDto(Expenses item) {
        if ( item == null ) {
            return null;
        }

        ExpensesCardDto expensesCardDto = new ExpensesCardDto();

        return expensesCardDto;
    }
}
