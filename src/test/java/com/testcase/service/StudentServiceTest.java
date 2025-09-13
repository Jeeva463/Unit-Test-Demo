package com.testcase.service;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.boot.test.context.SpringBootTest;

import com.testcase.dto.StudentDto;
import com.testcase.entity.Student;
import com.testcase.repository.StudentRepository;


@ExtendWith(MockitoExtension.class)
@SpringBootTest(classes = Student.class)
public class StudentServiceTest {

	@Mock
    private StudentRepository studentRepository;

    @InjectMocks
    private StudentService studentService;

    @Test
    void testSave() {
        // Arrange
    	Student student = new Student();
        student.setStudentName("Jeeva");
        student.setStudentGender("Male");
        student.setStudentAge(25);
        
        //when(studentRepository.save(student)).thenReturn(student);//return value irundha mattum edhu use 
                                                                  //pannanum
        // Act
        studentService.save(student);

        // Assert
        verify(studentRepository).save(student);//Mocked object methods call 
                                                //aagudhaa? nu check pannudhu.
        //assertEquals("Success",student);//return panra value equal irukkanu check panradhu
    }
    
    @Test
    void testPost() {
    	Student student = new Student();
    	StudentDto studentDto = new StudentDto();
    	studentDto.setStudentName("Jeeva");
    	studentDto.setStudentGender("Male");
    	studentDto.setStudentAge(25);
        student.setStudentName(studentDto.getStudentName());
        student.setStudentGender(studentDto.getStudentGender());
        student.setStudentAge(studentDto.getStudentAge());
        
        when(studentRepository.save(any(Student.class))).thenReturn(student);
        //why use in any word=>StudentService create panra new Student() and edhula create
        //panra new Student()same and reference pakkum appo any kulla class koduthth reference pakkama andha class mattum eduththukkum
        StudentDto result = studentService.post(studentDto);
        
        verify(studentRepository).save(any(Student.class));
        assertEquals("Jeeva",result.getStudentName());
        assertEquals("Male",result.getStudentGender());
        assertEquals(25,result.getStudentAge());
        
    	
    }
    
    @Test
    void testPostAll() {
    	
    	List<StudentDto> dtoList = new ArrayList<>();
    	StudentDto dto1 = new StudentDto();
    	dto1.setStudentName("Jeeva");
    	dto1.setStudentGender("Male");
    	dto1.setStudentAge(25);
        StudentDto dto2 = new StudentDto();
        dto2.setStudentName("Jeeva");
        dto2.setStudentGender("Male");
        dto2.setStudentAge(25);
        dtoList.add(dto1);
        dtoList.add(dto2);
        //List<StudentDto> dtoList = Arrays.asList(dto1, dto2);//ipdium kodukkalam
        
        studentService.postAll(dtoList);
        
        verify(studentRepository,times(2)).save(any(Student.class));
        //yen times kodukkuromna studentRepository eththanai thadava save 
        //aagudhunu solla 
    }
    
    @Test
    void testGetAll() {
    	
    	List<Student> list = new ArrayList<>();
    	Student student = new Student();
        student.setStudentName("Jeeva");
        student.setStudentGender("Male");
        student.setStudentAge(25);
        list.add(student);
        
        when(studentRepository.findAll()).thenReturn(list);
        
        List<Student> studentList = studentService.getAll();
        
        verify(studentRepository).findAll();
        
        assertEquals(1, studentList.size()); // 1 record return aaguthu nu check
        assertEquals("Jeeva", studentList.get(0).getStudentName()); // data verify
    	
    }
    
    @Test
    void testGet() {
    	
    	List<Student> list = new ArrayList<>();
    	Student student = new Student();
    	student.setId(1l);
        student.setStudentName("Jeeva");
        student.setStudentGender("Male");
        student.setStudentAge(25);
        list.add(student);
        list.getClass();
        
        when(studentRepository.findAll()).thenReturn(list);
        
        List<StudentDto> studentDto = studentService.get();
        
        verify(studentRepository).findAll();
        
        assertAll(
        		() -> assertEquals(1,studentDto.size()),
        		() -> assertEquals(1L, studentDto.get(0).getId()),
                () -> assertEquals("Jeeva", studentDto.get(0).getStudentName()),
                () -> assertEquals("Male", studentDto.get(0).getStudentGender()),
                () -> assertEquals(25, studentDto.get(0).getStudentAge())
                );
        //yen assertAll edhai use panromna first line fail aanalum project stop aagamal
        //irukka and fail aana ellam show panni kaattum
    }
    
    @Test
    void testGetByid() {
    	
    	List<Student> list = new ArrayList<>();
    	Student student = new Student();
    	student.setId(1l);
        student.setStudentName("Jeeva");
        student.setStudentGender("Male");
        student.setStudentAge(25);
        Student student1 = new Student();
    	student1.setId(2l);
        student1.setStudentName("Maha");
        student1.setStudentGender("Female");
        student1.setStudentAge(20);
        list.add(student);
        list.add(student1);
        
        when(studentRepository.findById(list.get(0).getId())).thenReturn(Optional.of(student)); 
    	
        Optional<Student> studentDetails = studentService.getByid(list.get(0).getId());
        
        verify(studentRepository).findById(list.get(0).getId());
        
        assertEquals(list.get(0),studentDetails.get());
    }
    
    @Test
    void testGetId() {
    	List<Student> list = new ArrayList<>();
    	Student student = new Student();
    	student.setId(1l);
        student.setStudentName("Jeeva");
        student.setStudentGender("Male");
        student.setStudentAge(25);
        Student student1 = new Student();
    	student1.setId(2l);
        student1.setStudentName("Maha");
        student1.setStudentGender("Female");
        student1.setStudentAge(20);
        list.add(student);
        list.add(student1);
    	
        when(studentRepository.findById(list.get(0).getId())).thenReturn(Optional.of(student)); 

        StudentDto studentDto = studentService.getId(list.get(0).getId());
        
        verify(studentRepository).findById(list.get(0).getId());
 
        assertAll(
                () -> assertEquals(student.getId(), studentDto.getId()),
                () -> assertEquals(student.getStudentName(), studentDto.getStudentName()),
                () -> assertEquals(student.getStudentGender(), studentDto.getStudentGender()),
                () -> assertEquals(student.getStudentAge(), studentDto.getStudentAge())
            );    
        }
    
    @Test
    void testPut() {
    	Student student = new Student();
    	student.setId(1l);
        student.setStudentName("Jeeva");
        student.setStudentGender("Male");
        student.setStudentAge(25);
        
        Student studentRequest = new Student();
        studentRequest.setId(1l);
        studentRequest.setStudentName("Maaran");
        studentRequest.setStudentGender("Male");
        studentRequest.setStudentAge(35);
        
        student.setId(studentRequest.getId());
        student.setStudentName(studentRequest.getStudentName());
        student.setStudentGender(studentRequest.getStudentGender());
        student.setStudentAge(studentRequest.getStudentAge());
    	
        when(studentRepository.findById(student.getId())).thenReturn(Optional.of(student));//edhai use panna reason dbla 
        //irundhu data edukkurom adhai inga mention panlana real dbla poi check pannum adhukku tha

        studentService.put(student.getId(),studentRequest);
        
        verify(studentRepository).save(student);
        
        assertEquals("Maaran", student.getStudentName());
        assertEquals(35, student.getStudentAge());//doubta irundha extra check panni paththukalam
    }
    
    @Test
    void testPutdetails() {
    	
    	Student student = new Student();
    	student.setId(1l);
        student.setStudentName("Jeeva");
        student.setStudentGender("Male");
        student.setStudentAge(25);
        
        StudentDto studentDto = new StudentDto();
        studentDto.setId(1l);
        studentDto.setStudentName("Maaran");
        studentDto.setStudentGender("Male");
        studentDto.setStudentAge(35);
        
        student.setId(studentDto.getId());
        student.setStudentName(studentDto.getStudentName());
        student.setStudentGender(studentDto.getStudentGender());
        student.setStudentAge(studentDto.getStudentAge());
    	
        when(studentRepository.findById(student.getId())).thenReturn(Optional.of(student));//edhai use panna reason dbla 

        studentService.putdetails(student.getId(),studentDto);
        
        verify(studentRepository).save(student);
        
        assertEquals("Maaran", student.getStudentName());
        assertEquals(35, student.getStudentAge());
    }
    
    @Test
    void testDeleteDetails() {
    	
    	Student student = new Student();
    	student.setId(1l);
        student.setStudentName("Jeeva");
        student.setStudentGender("Male");
        student.setStudentAge(25);
    	
        studentService.deleteDetails(student.getId());
        
        verify(studentRepository).deleteById(student.getId());
    }
}
