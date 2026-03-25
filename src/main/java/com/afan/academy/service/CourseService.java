package com.afan.academy.service;

import com.afan.academy.dto.CourseResponse;
import com.afan.academy.dto.CreateCourseRequest;

import java.util.List;

public interface CourseService {
    CourseResponse create(CreateCourseRequest request);
    List<CourseResponse> list();
}