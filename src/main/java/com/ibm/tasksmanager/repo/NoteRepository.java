package com.ibm.tasksmanager.repo;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ibm.tasksmanager.entity.NoteEntity;

@Repository
public interface NoteRepository  extends JpaRepository<NoteEntity,Integer>{

	List<NoteEntity> findByTask_TaskId(int TaskId);

}
