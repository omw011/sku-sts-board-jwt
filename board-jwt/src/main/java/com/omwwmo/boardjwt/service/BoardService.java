package com.omwwmo.boardjwt.service;

import java.util.Optional;

import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import com.omwwmo.boardjwt.domain.Board;
import com.omwwmo.boardjwt.repository.BoardRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class BoardService {
	private final BoardRepository boardRepository;
	
	public Board getArticle(int articleNo) throws DataAccessException {
		Optional<Board> _board = boardRepository.findById(articleNo);
		Board board = null;
		if (_board.isPresent()) {
			board = _board.get();
		}
		return board;
	}
}
