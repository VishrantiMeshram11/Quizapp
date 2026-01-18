import { useState } from 'react'
import './App.css'

const  questions =[
    {
    question: "Q1.What does HTML stand for?",
    options: [
      "Hyper Tool Markup Language",
      "Hyper Text Markup Language",
      "High Text Markup Language",
      "Hyperlinks Text Mark Language"
    ],
    correctAnswer:1
    },
    {
    question: "Q2.application.properties file is used for:",
    options: ["Writing business logic", "Application configuration", "UI styling", "Database queries"],
    correctAnswer: 1
  },
  {
  question: "Q3.Which annotation starts a Spring Boot application?",
  options: ["@EnableSpring", "@SpringApplication", "@SpringBootApplication", "@Boot"],
  correctAnswer: 2
},
{
 question: "Q.4Which file extension is used for CSS?",
  options: [".html", ".js", ".css", ".java"],
  correctAnswer: 2
},
{
  question: "Q.5Which annotation handles GET requests?",
  options: ["@PostMapping", "@PutMapping", "@GetMapping", "@DeleteMapping"],
  correctAnswer: 2
}

  ];
function App() {
  const[currentQues, setCurrentQues] = useState(0);
  const[selectOption, setSelectOption] = useState(null);
  const[score, setScore] = useState(0);
  const[showResult, setShowResult ] = useState(false);

  const handleNext = () =>{
    if(selectOption == questions[currentQues].correctAnswer){
      setScore(score+1);
    }
    setSelectOption(null);

    if(currentQues+1 <questions.length){
      setCurrentQues(currentQues + 1);
    }else{
      setShowResult(true);
    }
  }

  const restartQuiz = () =>{
    setCurrentQues(0);
    setSelectOption(null);
    setScore(0);
    setShowResult(false);
  }
  return (
    <>
      <div className='app'>
        <h1>Quiz App</h1>
        {showResult?(
          <div className='result'>
            <h2>Final Result</h2>
            <p>Your Score:<strong>{score}</strong>/ {questions.length}
            </p>
            <button onClick={restartQuiz}>Restart Quiz</button>
            </div>
        ):(
          <div className='quiz'>
          <h3>
            Question{currentQues + 1} of {questions.length}
          </h3>
          <p className='question'>
            {questions[currentQues].question}
          </p>
          <div className='options'>
           {questions[currentQues].options.map((option , index) =>
           <label key= {index} className='option'>
            <input type='radio' name='option' value={index} 
            checked={selectOption == index} onChange={() => setSelectOption(index)}/>
            {option}
           </label>
          )}
          </div>
          <div className='next'>
            <button onClick={handleNext} disabled={selectOption == null}>Next</button>
          </div>
          
          </div>
        )}
      
      </div>

    </>
  );
}

export default App
