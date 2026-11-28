package com.mvt.paitentservice.patient;
import java.util.*; 
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
@RestController 
@RequestMapping("/api/patients") 
public class PatientController { 
	private final PatientService service; 
	public PatientController(PatientService s){service=s;}
	@GetMapping 
	public List<Patient> all(){
		return service.all();
		} @GetMapping("/{id}") 
		public Patient one(@PathVariable Long id){
			return service.one(id);} 
		@PostMapping 
		public ResponseEntity<Patient> create(@RequestBody Patient e){
			return ResponseEntity.status(HttpStatus.CREATED).body(service.save(e));
			}
		@PutMapping("/{id}")
		public Patient update(@PathVariable Long id,@RequestBody Patient e){
			e.setId(id);return service.save(e);} @DeleteMapping("/{id}") 
			public ResponseEntity<Void> delete(@PathVariable Long id){
				service.delete(id);
				return ResponseEntity.noContent().build();}
			}