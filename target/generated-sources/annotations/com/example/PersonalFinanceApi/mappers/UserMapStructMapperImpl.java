package com.example.PersonalFinanceApi.mappers;

import com.example.PersonalFinanceApi.Dtos.UserDto;
import com.example.PersonalFinanceApi.models.User;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-06-12T22:37:46+0200",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.11 (Microsoft)"
)
@Component
public class UserMapStructMapperImpl implements UserMapStructMapper {

    @Override
    public User toEntity(UserDto item) {
        if ( item == null ) {
            return null;
        }

        User.UserBuilder user = User.builder();

        user.id( item.getId() );
        user.firstName( item.getFirstName() );
        user.lastName( item.getLastName() );
        user.email( item.getEmail() );
        user.password( item.getPassword() );
        user.role( item.getRole() );

        return user.build();
    }

    @Override
    public UserDto toDto(User item) {
        if ( item == null ) {
            return null;
        }

        UserDto userDto = new UserDto();

        userDto.setId( item.getId() );
        userDto.setFirstName( item.getFirstName() );
        userDto.setLastName( item.getLastName() );
        userDto.setEmail( item.getEmail() );
        userDto.setPassword( item.getPassword() );
        userDto.setRole( item.getRole() );

        return userDto;
    }

    @Override
    public UserDto toCardDto(User item) {
        if ( item == null ) {
            return null;
        }

        UserDto userDto = new UserDto();

        userDto.setId( item.getId() );
        userDto.setFirstName( item.getFirstName() );
        userDto.setLastName( item.getLastName() );
        userDto.setEmail( item.getEmail() );
        userDto.setPassword( item.getPassword() );
        userDto.setRole( item.getRole() );

        return userDto;
    }
}
