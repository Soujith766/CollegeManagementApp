import axios from "axios";
import { useEffect, useState } from "react"

const Notice = () => {

    const [notice, setNotice] = useState([]);
    const token = localStorage.getItem("token")

    useEffect(() => {
        const handleSubmit = async () => {

            try {
                const response = await axios.get("http://localhost:8484/notice", {
                    headers: {
                        Authorization: `Bearer ${token}`,
                    }
                })
                console.log("Notices:", response.data);
                setNotice(response.data);
            } catch (error) {
                console.log("Error in getting notices..");
            }

        }; handleSubmit();
    }, []
    )

    return (
        (
            <div className=" p-6  max-w-3xl mx-auto">
                <h1 className="text-3xl font-bold mb-4 text-blue-600">All Notices</h1>

                <div className="grid gap-4">
                    {notice.length === 0 ? (
                        <p>No notices available.</p>
                    ) : (
                        notice.map((item, i) => <NoticeCard key={i} notice={item} />)
                    )}
                </div>
            </div>
        )

    )

}

const NoticeCard = ({ notice }) => {

    const [extended, setExtended] = useState(false);

    const shortText = notice.message.length > 100
        ? notice.message.slice(0, 100) : notice.message;

    return (
        <div>
            <h2 className="text-xl font-semibold mb-2">{notice.notice_title}</h2>
            <p className="text-gray-700">
                {
                    extended ? notice.message : shortText
                }
                {
                    notice.message.length > 100 && (
                        <span
                            className="text-blue-600 ml-2 cursor-pointer"
                            onClick={() => setExtended(!extended)}>
                            {extended ? "Reas Less" : "Read More"}
                        </span>
                    )
                }
            </p>
        </div>
    )

}
export default Notice;