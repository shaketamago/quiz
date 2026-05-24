package com.example.quiz.repository;

import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.CrudRepository;

import com.example.quiz.entity.Quiz;

//Quizテーブル：RepositoryImpl
public interface QuizRepository extends CrudRepository<Quiz, Integer>{
	
	//quizテーブルのidカラムを1件ランダムで取得するSQLを記載
	@Query("SELECT id FROM quiz ORDER BY RANDOM() limit 1")
	Integer getRandomId();

}
