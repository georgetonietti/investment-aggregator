package com.dev.investment_aggregator.service;

import com.dev.investment_aggregator.DTO.CreateUserDTO;
import com.dev.investment_aggregator.DTO.ResponseUserDTO;
import com.dev.investment_aggregator.DTO.UpdateUserDTO;
import com.dev.investment_aggregator.entity.User;
import com.dev.investment_aggregator.repository.UserRepository;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.ArgumentCaptor;
import org.mockito.Captor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Captor
    private ArgumentCaptor<User> userArgumentCaptor;

    @Captor
    private ArgumentCaptor<UUID> uuidArgumentCaptor;

    @Nested
    class CreateUser {

        @Test
        @DisplayName("Should create a user successfully")
        void shouldCreateAUser() {
            //Arrange
            User user = User.builder()
                    .userName("testUser")
                    .email("testEmail@gmail.com")
                    .password("testPassword")
                    .build();

            doReturn(user).when(userRepository).save(userArgumentCaptor.capture());

            CreateUserDTO input = new CreateUserDTO(
                    "testUser",
                    "testEmail@gmail.com",
                    "testPassword"
            );

            //Act
            ResponseUserDTO output = userService.createUser(input);

            //Assert
            assertNotNull(output);

            User userCaptured = userArgumentCaptor.getValue();

            assertEquals(input.userName(), userCaptured.getUserName());
            assertEquals(input.email(), userCaptured.getEmail());
            assertEquals(input.password(), userCaptured.getPassword());
        }

        @Test
        @DisplayName("Should throw an exception when user creation fails")
        void shouldThrowExceptionWhenUserCreationFails() {
            //Arrange
            doThrow(new RuntimeException()).when(userRepository).save(any());
            CreateUserDTO input = new CreateUserDTO(
                    "testUser",
                    "testEmail@gmail.com",
                    "testPassword"
            );

            //Act & Assert
            assertThrows(RuntimeException.class, () -> userService.createUser(input));
        }

    }

    @Nested
    class GetUserById {

        @Test
        @DisplayName("Should get a user by id success when optional is present")
        void shouldGetUserByIdWhenOptionalIsPresent() {
            //Arrange
            User user = User.builder()
                    .userName("testUser")
                    .email("testEmail@gmail.com")
                    .password("testPassword")
                    .build();

            doReturn(Optional.of(user)).when(userRepository).findById(uuidArgumentCaptor.capture());

            //Act
            ResponseUserDTO output = userService.getUserById(user.getUserId());

            //Assert
            assertNotNull(output);
            assertEquals(user.getUserId(), uuidArgumentCaptor.getValue());
            assertEquals(user.getUserId(), output.userId());
        }


        @Test
        @DisplayName("Should throw an exception when user not found")
        void shouldThrowExceptionWhenUserNotFound() {
            UUID userID = UUID.randomUUID();

            //Arrange
            doReturn(Optional.empty()).when(userRepository).findById(any());

            //Act & Assert
            assertThrows(RuntimeException.class, () -> userService.getUserById(userID));
        }

    }

    @Nested
    class GetUsers {

        @Test
        @DisplayName("Should get all users successfully")
        void shouldGetAllUsersWithSuccess() {
            //Arrange
            User user = User.builder()
                    .userName("testUser")
                    .email("testEmail@gmail.com")
                    .password("testPassword")
                    .build();

            List<User> userList = List.of(user);

            doReturn(userList).when(userRepository).findAll();

            //Act
            List<ResponseUserDTO> output = userService.getUsers();

            //Assert
            assertNotNull(output);
            assertEquals(userList.size(), output.size());
            assertEquals(userList.getFirst().getUserId(), output.getFirst().userId());
        }

        @Test
        @DisplayName("Should get all users successfully when user list is empty")
        void shouldGetAllUsersWithSuccessIsEmpty() {
            //Arrange
            doReturn(List.of()).when(userRepository).findAll();

            //Act
            List<ResponseUserDTO> output = userService.getUsers();

            //Assert
            assertEquals(List.of(), output);
            assertEquals(0, output.size());
        }
    }

    @Nested
    class DeleteUserById {

        @Test
        @DisplayName("Should delete a user by id successfully")
        void shouldDeleteUserByIdWithSuccess() {
            //Arrange
            UUID userID = UUID.randomUUID();

            doReturn(true).when(userRepository).existsById(uuidArgumentCaptor.capture());
            doNothing().when(userRepository).deleteById(uuidArgumentCaptor.capture());

            //Act
            userService.deleteUserById(userID);

            //Assert
            List<UUID> capturedValues = uuidArgumentCaptor.getAllValues();

            assertEquals(userID, capturedValues.get(0));
            assertEquals(userID, capturedValues.get(1));
            verify(userRepository, times(1)).existsById(capturedValues.get(0));
            verify(userRepository, times(1)).deleteById(capturedValues.get(1));
        }

        @Test
        @DisplayName("Should throw an exception when user to delete is not found")
        void shouldThrowExceptionWhenUserToDeleteIsNotFound() {
            UUID userID = UUID.randomUUID();

            //Arrange
            doReturn(false).when(userRepository).existsById(uuidArgumentCaptor.capture());

            //Act & Assert
            assertThrows(RuntimeException.class, () -> userService.deleteUserById(userID));
            verify(userRepository, times(1)).existsById(uuidArgumentCaptor.getValue());
            verify(userRepository, times(0)).deleteById(any());
        }
    }

    @Nested
    class UpdateUserById {

        @Test
        @DisplayName("Should update a user by id successfully when user exists")
        void shouldUpdateUserByIdWithSuccess() {
            //Arrange
            UUID userID = UUID.randomUUID();

            User user = User.builder()
                    .userId(userID)
                    .userName("testUser")
                    .email("testEmail@gmail.com")
                    .password("testPassword")
                    .build();

            UpdateUserDTO updateUserDTO = new UpdateUserDTO("updatedTestUser");

            doReturn(Optional.of(user)).when(userRepository).findById(uuidArgumentCaptor.capture());
            doReturn(user).when(userRepository).save(userArgumentCaptor.capture());



            //Act
            userService.updateUserById(user.getUserId(), updateUserDTO);

            //Assert
            User userCaptured = userArgumentCaptor.getValue();

            assertEquals(user.getUserId(), userCaptured.getUserId());
            assertEquals(updateUserDTO.userName(), userCaptured.getUserName());
            assertEquals(uuidArgumentCaptor.getValue(), userCaptured.getUserId());

            verify(userRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(userRepository, times(1)).save(userCaptured);
        }

        @Test
        @DisplayName("Should throw an exception when user to update is not found")
        void shouldThrowExceptionWhenUserToUpdateIsNotFound() {
            UUID userId = UUID.randomUUID();

            UpdateUserDTO updateUserDTO = new UpdateUserDTO("updatedTestUser");

            //Arrange
            doReturn(Optional.empty()).when(userRepository).findById(uuidArgumentCaptor.capture());

            //Act & Assert
            assertThrows(RuntimeException.class, () -> userService.updateUserById(userId, updateUserDTO));
            assertEquals(userId, uuidArgumentCaptor.getValue());
            verify(userRepository, times(1)).findById(uuidArgumentCaptor.getValue());
            verify(userRepository, times(0)).save(any());
        }
    }
}