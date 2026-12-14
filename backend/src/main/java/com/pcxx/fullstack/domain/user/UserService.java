package com.pcxx.fullstack.domain.user;

import com.pcxx.fullstack.common.BusinessException;
import com.pcxx.fullstack.domain.user.dto.UserCreateRequest;
import com.pcxx.fullstack.domain.user.dto.UserResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    private final UserRepository repository;

    public List<UserResponse> list() {
        return repository.findAll().stream().map(UserResponse::from).toList();
    }

    public UserResponse get(Long id) {
        return repository.findById(id)
                .map(UserResponse::from)
                .orElseThrow(() -> new BusinessException(404, "用户不存在"));
    }

    @Transactional
    public UserResponse create(UserCreateRequest request) {
        if (repository.existsByUsername(request.getUsername())) {
            throw new BusinessException(409, "用户名已存在");
        }
        User user = new User();
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        return UserResponse.from(repository.save(user));
    }

    @Transactional
    public UserResponse update(Long id, UserCreateRequest request) {
        User user = repository.findById(id)
                .orElseThrow(() -> new BusinessException(404, "用户不存在"));
        if (!user.getUsername().equals(request.getUsername())
                && repository.existsByUsername(request.getUsername())) {
            throw new BusinessException(409, "用户名已存在");
        }
        user.setUsername(request.getUsername());
        user.setEmail(request.getEmail());
        return UserResponse.from(repository.save(user));
    }

    @Transactional
    public void delete(Long id) {
        if (!repository.existsById(id)) {
            throw new BusinessException(404, "用户不存在");
        }
        repository.deleteById(id);
    }
}
