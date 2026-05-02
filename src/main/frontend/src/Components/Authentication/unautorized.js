import { useNavigate } from "react-router-dom"
import Login from "./login"


const Unauthorized=()=>{

    const navigate=useNavigate();

    

    return(
        <div>
            <h3>Invalid Credetials...try againg</h3>
            <button onClick={()=>navigate("/")}>Try again </button>
        </div>
    )

}
export default Unauthorized;