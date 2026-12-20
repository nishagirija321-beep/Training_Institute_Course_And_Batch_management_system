export interface Course { courseId?:number; courseCode:string; title:string; category:string; durationHours:number; fee:number; description?:string; active:boolean; }
export interface Trainer { trainerId?:number; trainerCode:string; fullName:string; email:string; phone?:string; expertise:string; active:boolean; }
export interface Student { studentId?:number; studentCode:string; fullName:string; email:string; phone?:string; qualification?:string; registrationDate:string; status:string; }
export interface Batch { batchId?:number; batchCode:string; course:{courseId:number}; trainer:{trainerId:number}; startDate:string; endDate:string; mode:string; capacity:number; status:string; }
export interface Enrolment { enrollmentId?:number; student:{studentId:number}; batch:{batchId:number}; enrollmentDate:string; status:string; attendancePercentage:number; remarks?:string; }
