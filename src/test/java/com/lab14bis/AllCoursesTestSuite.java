package com.lab14bis;

import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;



@Suite
@SelectClasses({
        CourseTest.class,
        OnlineCourseTest.class,
        OnSiteCourseTest.class
})
@IncludeTags({ "smoke", "regression" }) 
public class AllCoursesTestSuite {
}

