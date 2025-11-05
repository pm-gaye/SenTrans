/**
 * 
 */
const steps = document.querySelectorAll('.circle');
   const stepContents = document.querySelectorAll('.step-content');
   let currentStep = 1;

   function showStep(step) {
     stepContents.forEach((s, i) => {
       s.classList.toggle('hidden', i + 1 !== step);
     });
     steps.forEach((c, i) => {
       c.classList.toggle('active', i + 1 === step);
       c.classList.toggle('completed', i + 1 < step);
     });
     currentStep = step;
     document.querySelector('.scroll-area').scrollTop = 0;
   }

   function nextStep(step) {
	console.log("it's working");
     if (step === 3) return;
     showStep(step + 1);
   }

   function prevStep(step) {
     if (step === 1) return;
     showStep(step - 1);
   }

   document.getElementById('multiForm').addEventListener('submit', e => {
     e.preventDefault();
     alert('Merci ! Votre formulaire est bien envoyé ✅');
   });