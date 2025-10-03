import { RefinedResponse } from "k6/http";
import { sleep } from "k6";
import client from "./client.ts";

export const options = {
    iterations: 100,
    vus: 100
}

export const setup = () => {
    console.log("Doing some setup...")
}

export default function () {

    const response: RefinedResponse<any> = client.get("/api/v1/customers");


    if (response.status !== 200) {
        console.log(response.error)
    } else {
        console.log(response.json())
    }
    sleep(20)
}
