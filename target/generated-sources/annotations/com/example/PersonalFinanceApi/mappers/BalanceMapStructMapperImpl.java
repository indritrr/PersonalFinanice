package com.example.PersonalFinanceApi.mappers;

import com.example.PersonalFinanceApi.Dtos.BalanceCardDto;
import com.example.PersonalFinanceApi.Dtos.BalanceDto;
import com.example.PersonalFinanceApi.models.Balance;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-12T22:37:46+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.11 (Microsoft)"
)
@Component
public class BalanceMapStructMapperImpl implements BalanceMapStructMapper {

    @Override
    public Balance toEntity(BalanceDto item) {
        if ( item == null ) {
            return null;
        }

        Balance balance = new Balance();

        balance.setId( item.getId() );
        balance.setUserId( item.getUserId() );
        balance.setBudget( item.getBudget() );
        balance.setSource( item.getSource() );
        balance.setDate( item.getDate() );

        return balance;
    }

    @Override
    public BalanceDto toDto(Balance item) {
        if ( item == null ) {
            return null;
        }

        BalanceDto balanceDto = new BalanceDto();

        balanceDto.setId( item.getId() );
        balanceDto.setUserId( item.getUserId() );
        balanceDto.setBudget( item.getBudget() );
        balanceDto.setSource( item.getSource() );
        balanceDto.setDate( item.getDate() );

        return balanceDto;
    }

    @Override
    public BalanceCardDto toCardDto(Balance item) {
        if ( item == null ) {
            return null;
        }

        BalanceCardDto balanceCardDto = new BalanceCardDto();

        return balanceCardDto;
    }
}
